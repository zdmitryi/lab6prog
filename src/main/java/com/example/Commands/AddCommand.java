package com.example.Commands;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import com.example.Models.StudyGroup;
import com.example.Utilities.CollectionManager;
import com.example.Utilities.Console;
import com.example.Utilities.ConsoleForScript;


public class AddCommand extends Command{
    private static final Logger logger = LoggerFactory.getLogger(AddCommand.class);
    private final CollectionManager collectionManager;
    private final Console console;
    private static boolean isInScript;
    private final ConsoleForScript consoleForScript;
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
        logger.trace("Команда add начала свою работу");

        if (args.length > 0){
            logger.warn("Команде add передано некорректное количество аргументов");
            System.out.println("Ошибка: Команда add не принимает аргументы");
            return;
        }
        StudyGroup group;
        if (isInScript){
            group = consoleForScript.createGroup();
        } else {
            group = console.createGroup();
        }

        collectionManager.getCollection().add(group);

        System.out.println("Группа успешно добавлена");
        logger.trace("Команда add закончила свою работу");

    }
    public AddCommand(String name, String description, CollectionManager collectionManager, Console console, ConsoleForScript consoleForScript){
        super(name, description);
        this.collectionManager = collectionManager;
        this.console = console;
        this.consoleForScript = consoleForScript;
        }

}
