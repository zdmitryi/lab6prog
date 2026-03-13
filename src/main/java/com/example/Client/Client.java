package com.example.Client;
import java.io.IOException;
public class Client {
    public static void main(String[] args) throws IOException{
        ClientNetworkManager manager = new ClientNetworkManager("localhost", 12345);
        CommandValidator validator = new CommandValidator(manager);
        Reader reader = new Reader(validator, manager);
        manager.connect();
        try {
        validator.initialize();
        } catch (Exception e) {
            return;
        }
        System.out.println("Приложение успешно запущено. Введите help для списка всех команд.");
        while (manager.isRunning()){
            try {
                reader.readCommand();
            } catch (Exception e) {}
        }
    }
}
