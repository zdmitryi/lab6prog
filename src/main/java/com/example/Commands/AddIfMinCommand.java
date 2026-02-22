package com.example.Commands;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import com.example.Models.StudyGroup;
import com.example.Utilities.CollectionManager;
import com.example.Utilities.Console;
import com.example.Utilities.ConsoleForScript;
import com.example.Utilities.WrapperForCollection;

public class AddIfMinCommand extends Command {
    private static final Logger logger = LoggerFactory.getLogger(AddIfMinCommand.class);
    private final CollectionManager collectionManager;
    private final Console console;
    private final WrapperForCollection wrapper;
    private final ConsoleForScript consoleForScript;
    private static boolean isInScript;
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
        logger.trace("Команда addIfMinCommand начала свою работу");

        if (args.length > 0){
            logger.warn("Не переданы аргументы команде addIfMin");
            System.out.println("Ошибка: Команда add не принимает аргументы");
            return;
        }
        StudyGroup group;
        if (isInScript){
            group = consoleForScript.createGroup();
        } else group = console.createGroup();

        wrapper.sort();

        if (group.compareTo(wrapper.getGroups().get(0)) < 0) {
            collectionManager.getCollection().add(group);
            System.out.println("Группа успешно добавлена");
        } else System.out.println("Группа не была добавлена");

        logger.trace("Команда AddIfMinCommand закончила свою работу");
    }

    
    public AddIfMinCommand(String name, String description, CollectionManager collectionManager, Console console, WrapperForCollection wrapper, ConsoleForScript consoleForScript){
        super(name, description);
        this.collectionManager = collectionManager;
        this.console = console;
        this.wrapper = wrapper;
        this.consoleForScript = consoleForScript;
    }

}
