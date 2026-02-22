package com.example.Commands;

import com.example.Utilities.CommandManager;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class HistoryCommand extends Command{
    private final CommandManager commandManager;
    private static final Logger logger = LoggerFactory.getLogger(HistoryCommand.class);
    /** 
     * @param args
     */
    @Override
    public void execute(String[] args){
        logger.trace("Команда history начала свою работу");
        if (args.length > 0){
            logger.warn("Команде history передано некорректное количество аргументов");
            System.out.println("Ошибка: Команда history не принимает аргументы");
            return;
        }

        for (Command c: commandManager.getHistory()) System.out.println(c.getName());
        logger.trace("Команда history закончила свою работу");

    };
    public HistoryCommand(String name, String description, CommandManager commandManager){
        super(name, description);
        this.commandManager = commandManager;
    }
}
