package com.example.Commands;

import com.example.Models.StudyGroup;
import com.example.Utilities.CollectionManager;
import com.example.Utilities.Console;
import com.example.Utilities.ConsoleForScript;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;


public class RemoveGreaterCommand extends Command {
    private final CollectionManager collectionManager;
    private final Console console;
    private final ConsoleForScript consoleForScript;
    private static boolean isInScript;
    
    private static final Logger logger = LoggerFactory.getLogger(RemoveGreaterCommand.class);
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
        logger.trace("Команда removeGreater начала свою работу");
        if (args.length > 0){
            logger.warn("Команде removeGreater передано некорректное количество аргументов");
            System.out.println("Ошибка: Команда removeGreater не принимает аргументы");
            return;
        }

        StudyGroup group;
        if (isInScript){
            group = consoleForScript.createGroup();
        } else group = console.createGroup();

        for (StudyGroup g : collectionManager.getCollection()) {
            if (group.compareTo(g) > 0) collectionManager.getCollection().remove(g);
        }
        logger.trace("Команда removeGreater закончила свою работу");

    };
    public RemoveGreaterCommand(String name, String description, CollectionManager collectionManager, Console console, ConsoleForScript consoleForScript){
        super(name, description);
        this.collectionManager = collectionManager;
        this.console = console;
        this.consoleForScript = consoleForScript;
    }
}
