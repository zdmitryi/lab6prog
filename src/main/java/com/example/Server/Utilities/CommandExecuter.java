package com.example.Server.Utilities;

import java.io.IOException;
import java.nio.channels.SocketChannel;
import java.util.HashMap;

import com.example.Common.CommandRequest;
import com.example.Common.Models.StudyGroup;
import com.example.Server.Commands.Command;


public class CommandExecuter {
    private final ServerNetworkManager manager;
    private final CommandManager commandManager;
    public CommandExecuter(ServerNetworkManager manager, CommandManager commandManager){
        this.manager = manager;
        this.commandManager = commandManager;
    }
    public void executeCommand(CommandRequest request, SocketChannel currentClient) throws IOException{
        String commandName = request.commandName();
        String[] args = request.stringArgs();
        StudyGroup group = request.group();
        HashMap<String, Command> map = commandManager.getListOfCommand();
        while (true){
        if (map.containsKey(commandName)) {
                try {
                Command c = map.get(commandName);
                manager.send(c.execute(args, group), currentClient.keyFor(manager.getSelector()));
                commandManager.addToHistory(c);
                return;
                } catch (IllegalArgumentException e) {
                    System.out.println(e);
                    return;
                }
        }
        return;
    }
    }
    
    
}
