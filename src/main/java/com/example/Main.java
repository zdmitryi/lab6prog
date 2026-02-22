package com.example;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

import com.example.Commands.AddCommand;
import com.example.Commands.AddIfMinCommand;
import com.example.Commands.ClearCommand;
import com.example.Commands.CountLessThanGroupAdminCommand;
import com.example.Commands.ExecuteScriptCommand;
import com.example.Commands.ExitCommand;
import com.example.Commands.HelpCommand;
import com.example.Commands.HistoryCommand;
import com.example.Commands.InfoCommand;
import com.example.Commands.PrintFieldDescendingStudentsCountCommand;
import com.example.Commands.RemoveGreaterCommand;
import com.example.Commands.RemoveIdCommand;
import com.example.Commands.SaveCommand;
import com.example.Commands.ShowCommand;
import com.example.Commands.SumOfStudentsCommand;
import com.example.Commands.UpdateIdCommand;
import com.example.Models.StudyGroup;
import com.example.Utilities.CollectionManager;
import com.example.Utilities.CommandManager;
import com.example.Utilities.Console;
import com.example.Utilities.ConsoleForScript;
import com.example.Utilities.FileManager;
import com.example.Utilities.WrapperForCollection;

public class Main {
    /** 
     * @param args
     */
    public static void main(String[] args) {
        CollectionManager collectionManager = new CollectionManager();
        FileManager fileManager = new FileManager();
        fileManager.setNameOfFile();
        CommandManager commandManager = new CommandManager();
        Console console = new Console();
        ConsoleForScript consoleForScript = new ConsoleForScript();
        console.setCommandManager(commandManager);
        consoleForScript.setCommandManager(commandManager);
        WrapperForCollection wrapper = new WrapperForCollection();  
        collectionManager.setCollection(fileManager.loadCollection(fileManager.getNameOfFile()));
        List<StudyGroup> list = new ArrayList<>(collectionManager.getCollection());
        wrapper.setGroups(list);
        wrapper.sort();
        commandManager.register(new AddCommand("add", "Добавляет новый эелемент в коллекцию", collectionManager, console, consoleForScript));
        commandManager.register(new AddIfMinCommand("addIfMin", "Добавляет новый элеменет в коллекцию, если количество студентов в новой группе меньше, чем у любой другой группы из коллекции", collectionManager, console, wrapper, consoleForScript));
        commandManager.register(new ClearCommand("clear", "Отчищает всю коллекцию", collectionManager));
        commandManager.register(new CountLessThanGroupAdminCommand("countLessThanGroupAdmin", "Выводит количество групп, у которых вес админа меньше введенного", wrapper, console, consoleForScript));
        commandManager.register(new ExecuteScriptCommand("executeScript", "Выполняет скрипт из переданного файла", consoleForScript));
        commandManager.register(new ExitCommand("exit", "Завершает работу приложения", console));
        commandManager.register(new HelpCommand("help", "Выводит имена и описания всех команд", commandManager));
        commandManager.register(new HistoryCommand("history", "Выводит последние 10 использованных команд", commandManager));
        commandManager.register(new InfoCommand("info", "Выводит общую информацию о коллекции", collectionManager));
        commandManager.register(new PrintFieldDescendingStudentsCountCommand("printField", "Выводит количество студентов в каждой группе из коллекции в порядке убывания", wrapper));
        commandManager.register(new RemoveGreaterCommand("removeGreater", "Удаляет из коллекции все элементы, превышающие заданный", collectionManager, console, consoleForScript));
        commandManager.register(new RemoveIdCommand("removeId", "Удаляет элемент из коллекции по ID", collectionManager));
        commandManager.register(new SaveCommand("save", "Сохраняет коллекцию в файл", collectionManager, fileManager));
        commandManager.register(new ShowCommand("show", "Выводит всю коллекцию", collectionManager));
        commandManager.register(new SumOfStudentsCommand("sumOFStudents", "Выводит суммарное количество студентов из всех групп коллекции", collectionManager));
        commandManager.register(new UpdateIdCommand("updateId", "Меняет элемент заданного ID на введенный", collectionManager, console, consoleForScript));
        System.out.println("Начало работы приложения");
        System.out.println(Charset.defaultCharset().name());
        while (console.isRunning()) { 
            console.readCommand();
        } 
    }
}