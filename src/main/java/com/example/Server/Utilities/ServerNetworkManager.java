package com.example.Server.Utilities;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.example.Common.CommandInfo;
import com.example.Common.CommandRequest;
import com.example.Common.CommandResponse;
import com.example.Server.Commands.Command;
import com.example.Server.Commands.SaveCommand;

public class ServerNetworkManager {
    private static final Logger logger = Logger.getLogger(ServerNetworkManager.class.getName());
    private SaveCommand saveCommand;
    private CommandManager commandManager;
    private ServerSocketChannel serverChannel;
    private final int port;
    private final String serverHost;
    CommandExecuter executer;
    private Selector selector;
    private boolean isRunning = true;
    

    public ServerNetworkManager(String serverHost, int port) {
        this.serverHost = serverHost;
        this.port = port;
    }

    public void setSaveCommand(SaveCommand saveCommand){
        this.saveCommand = saveCommand;
    }

    public void setExecuter(CommandExecuter executer){
        this.executer = executer;
    }

    public void setCommandManager(CommandManager commandManager){
        this.commandManager = commandManager;
    }

    public boolean isRunning(){
        return this.isRunning;
    }
    
    private long currentRequestId = 0;
    public void start() throws IOException {
    try {
        this.serverChannel = ServerSocketChannel.open();
        serverChannel.socket().bind(new InetSocketAddress(serverHost, port));
        serverChannel.configureBlocking(false);
        this.selector = Selector.open();
        serverChannel.register(selector, SelectionKey.OP_ACCEPT);
        logger.log(Level.INFO, "Запуск сервера на порту: {0}", port);
        System.out.println("Запуск сервера на порту: " + port);
        isRunning = true;
        while (isRunning && selector.isOpen()) {
            try {
                selector.select(500);
                for (SelectionKey key : selector.selectedKeys()) {
                    try {
                        if (key.isAcceptable()) {
                            ServerSocketChannel server = (ServerSocketChannel) key.channel();
                            SocketChannel client = server.accept();
                            client.configureBlocking(false);
                            client.register(selector, SelectionKey.OP_READ);
                            logger.log(Level.INFO, "Подключился новый клиент: {0}", client);
                        }
                        else if (key.isReadable()) {
                            try {
                                CommandRequest request = this.receive(key);
                                if (request == null) continue;
                                
                                if ("GET_COMMANDS".equals(request.commandName())) {
                                    this.sendInfo(commandManager, key);
                                    logger.log(Level.INFO, "Отправлена информация о командах");
                                } else {
                                    logger.log(Level.INFO, "Получен новый запрос: {0}", request.commandName());
                                    currentRequestId = request.requestId();
                                    executer.executeCommand(request, (SocketChannel) key.channel());
                                }
                            } catch (ClassNotFoundException e) {
                                this.send(new CommandResponse(currentRequestId, "Ошибка при десериализации", false), key);
                            }
                        }
                    } catch (IOException e) {
                        System.out.println("Ошибка клиента: " + e.getMessage());
                        key.cancel();
                        try {
                            key.channel().close();
                        } catch (IOException ex) {}
                    }
                }
                selector.selectedKeys().clear();
            } catch (IOException e) {
                System.out.println("Ошибка селектора: " + e.getMessage());
            }
        }
    } catch (Exception e) {
        System.out.println("Ошибка: " + e.getClass().getSimpleName());
    }
    }
    public void startConsoleListener() {
    new Thread(() -> {
        Scanner consoleScanner = new Scanner(System.in);
        while (isRunning) {
            try {
                String c = consoleScanner.nextLine();
                if ("stop".equals(c)) {
                    logger.info("Завершение работы сервера");
                    saveCommand.execute(new String[0], null);
                    isRunning = false;
                    if (selector != null && selector.isOpen()) {
                        selector.wakeup();
                    }
                    break;
                }
            } catch (Exception e) {
            }
        }
        consoleScanner.close();
    }).start();
    }
    public void close(){
        try {
            isRunning = false;
            this.serverChannel.close();
        } catch (IOException e){
            System.out.println("Ошибка при закрытии соединения: " +  e.getMessage());
        }
    }
    public CommandRequest receive(SelectionKey key) throws IOException, ClassNotFoundException {
    SocketChannel client = (SocketChannel) key.channel();
    ByteBuffer lenBuffer = ByteBuffer.allocate(4);
    while (lenBuffer.hasRemaining()) {
        int read = client.read(lenBuffer);
        if (read == -1) return null;
        if (read == 0) {
            return null;
        }
    }
    int dataLength = lenBuffer.flip().getInt();
    if (dataLength <= 0 || dataLength > 10000000) {
        throw new IOException("Некорректная длина: " + dataLength);
    }
    ByteBuffer dataBuffer = ByteBuffer.allocate(dataLength);
    while (dataBuffer.hasRemaining()) {
        int read = client.read(dataBuffer);
        if (read == -1) return null;
        if (read == 0) {
            return null;
        }
    }
    ByteArrayInputStream bais = new ByteArrayInputStream(dataBuffer.array());
    ObjectInputStream ois = new ObjectInputStream(bais);
    return (CommandRequest) ois.readObject();
    }
    public void send(CommandResponse response, SelectionKey key, int attempt) throws IOException {
    SocketChannel clientSocketChannel = (SocketChannel) key.channel();
    byte[] data = response.serialize();
    
    ByteBuffer lenBuffer = ByteBuffer.allocate(4);
    lenBuffer.putInt(data.length);
    lenBuffer.flip();
    while (lenBuffer.hasRemaining()) {
        clientSocketChannel.write(lenBuffer);
    }
    
    ByteBuffer buffer = ByteBuffer.wrap(data);
    try {
        while (buffer.hasRemaining()) {
            logger.log(Level.INFO, "Отправлен новый ответ");
            clientSocketChannel.write(buffer);
        }
    } catch (IOException e) {
        if (!clientSocketChannel.isOpen()) {
            key.cancel();
            return;
        }
        if (attempt > 4) return;
        this.send(new CommandResponse(currentRequestId, "Произошла ошибка при отправке", false), key, attempt + 1);
    } 
    }
    public void send(CommandResponse response, SelectionKey key) throws IOException{
        send(response.withNewId(currentRequestId), key, 1);
    }

    public void sendInfo(CommandManager m, SelectionKey key) throws IOException {
    List<CommandInfo> commands = new ArrayList<>();
    for (Command c : m.getListOfCommand().values()) {
        commands.add(new CommandInfo(
            c.getName(),
            c.getArgCount(),
            c.isNeedObject(),
            c.isNeedFile(),
            c.isNeedsOnlyAdmin()
        ));
    }
    
    ByteArrayOutputStream baos = new ByteArrayOutputStream();
    ObjectOutputStream oos = new ObjectOutputStream(baos);
    oos.writeObject(commands);
    oos.flush();
    byte[] data = baos.toByteArray();
    SocketChannel clientChannel = (SocketChannel) key.channel();
    ByteBuffer lenBuffer = ByteBuffer.allocate(4);
    lenBuffer.putInt(data.length);
    lenBuffer.flip();
    while (lenBuffer.hasRemaining()) {
        clientChannel.write(lenBuffer);
    }
    ByteBuffer buffer = ByteBuffer.wrap(data);
    while (buffer.hasRemaining()) {
        clientChannel.write(buffer);
    }
    }
    public Selector getSelector(){
        return this.selector;
    }
}



