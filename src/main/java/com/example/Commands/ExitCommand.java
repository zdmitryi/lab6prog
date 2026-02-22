package com.example.Commands;
import com.example.Utilities.Console;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;


public class ExitCommand extends Command {
    private final Console console;
    private static final Logger logger = LoggerFactory.getLogger(ExitCommand.class);

    /** 
     * @param args
     */
    @Override
    public void execute(String[] args){
        logger.trace("Команда exit начала свою работу");
        if (args.length > 0){
            System.out.println("Ошибка: Команда exit не принимает аргументы");
            logger.warn("Команде exit передано некорректное количество аргументов");
            return;
        }
        System.out.println("Работа приложения завершена");
        console.setIsRunning(false);
        logger.trace("Команда exit закончила свою работу");
    };
    public ExitCommand(String name, String description, Console console){
        super(name, description);
        this.console = console;
    }
}
