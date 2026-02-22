package com.example.Commands;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import com.example.Utilities.CommandManager;

public class HelpCommand extends Command{
    private final CommandManager commandManager;
    private static final Logger logger = LoggerFactory.getLogger(HelpCommand.class);
    /** 
     * @param args
     */
    @Override
    public void execute(String[] args){
        logger.trace("Команда help начала свою работу");
        if (args.length > 0){
            logger.warn("Команде help передано некорректное количество аргументов");
            System.out.println("Ошибка: Команда help не принимает аргументы");
            return;
        }

        for (Command c : commandManager.getListOfCommand().values()){
            System.out.printf("%s : %s%n", c.getName(), c.getDescription());
        }
        logger.trace("Команда help закончила свою работу");
    }
    public HelpCommand(String name, String description, CommandManager commandManager){
        super(name, description);
        this.commandManager = commandManager;

    }
}