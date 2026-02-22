package com.example.Commands;

import java.util.LinkedHashSet;

import com.example.Models.StudyGroup;
import com.example.Utilities.CollectionManager;
import com.example.Utilities.Console;
import com.example.Utilities.ConsoleForScript;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class UpdateIdCommand extends Command{
    private final CollectionManager collectionManager;
    private final Console console;
    private final ConsoleForScript consoleForScript;
    private static boolean isInScript;
    private static final Logger logger = LoggerFactory.getLogger(UpdateIdCommand.class);
    /** 
     * @param f
     */
    public static void setIsInScript(boolean f){
        isInScript = f;
    }
    /** 
     * @param args
     */
    @Override
    public void execute(String[] args){
        logger.trace("Команда updateID начала свою работу");
        if (args.length != 1){
            System.out.println("Ошибка: Команда updateId принимает один аргумент");
            logger.warn("Команде updateId передано некорректное количество аргументов");
            return;
        }
        int id;
        
        try {
        id = Integer.parseInt(args[0]);
        } catch (ArrayIndexOutOfBoundsException  | NumberFormatException e) {
            System.out.println("Некорректный ввод аргументов");
            logger.warn("Команде UpdateId передано некорректное количество аргументов");
            return;
        }

        LinkedHashSet<StudyGroup> collection = collectionManager.getCollection();

        for (StudyGroup g : collection) {
            if (g.getId() == id){
                collection.remove(g);
                StudyGroup group;
                if (isInScript) {
                    group = consoleForScript.createGroup();
                } else group = console.createGroup();
                group.setId(id);
                collection.add(group);
                System.out.println("Группа успешно переопределена");
                return;
            }
        }
        System.out.println("Не существует группы с таким id");

        logger.trace("Команда updateID закончила свою работу");

    };
    public UpdateIdCommand(String name, String description, CollectionManager collectionManager, Console console, ConsoleForScript consoleForScript){
        super(name, description);
        this.collectionManager = collectionManager;
        this.console = console;
        this.consoleForScript = consoleForScript;
    }
}
