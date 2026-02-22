package com.example.Commands;

import java.util.List;

import com.example.Models.Person;
import com.example.Models.StudyGroup;
import com.example.Utilities.Console;
import com.example.Utilities.ConsoleForScript;
import com.example.Utilities.WrapperForCollection;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class CountLessThanGroupAdminCommand extends Command {
    private final WrapperForCollection wrapper;
    private final Console console;
    private final ConsoleForScript consoleForScript;
    private static final Logger logger = LoggerFactory.getLogger(CountLessThanGroupAdminCommand.class);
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
        logger.trace("Команда countLess начала своё выполнение");

        if (args.length > 0){
            logger.warn("Не переданы аргументы команде countLess");
            System.out.println("Ошибка: Команда countLessThanGroupAdmin не принимает аргументы");
            return;
        }
        Person admin;
        List<StudyGroup> groups = wrapper.getGroups();
        if (isInScript) {
            admin = consoleForScript.readPerson();
        } else admin = console.readPerson();

        int counter = 0;
        for (StudyGroup g : groups) {
            if (g.getGroupAdmin().getWeight() < admin.getWeight()) ++counter;
        }

        System.out.printf("Количество таких админов: %s%n ", counter);
        logger.trace("Команда countLess закончила своё выполнение");


    };
    public CountLessThanGroupAdminCommand(String name, String description,  WrapperForCollection wrapper, Console console, ConsoleForScript consoleForScript){
        super(name, description);
        this.wrapper = wrapper;
        this.console = console;
        this.consoleForScript = consoleForScript;
    }
}
