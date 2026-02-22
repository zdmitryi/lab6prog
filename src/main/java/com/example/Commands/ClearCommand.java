package com.example.Commands;


import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import com.example.Utilities.CollectionManager;

public class ClearCommand extends Command{
    private final CollectionManager collectionManager;
    private static final Logger logger = LoggerFactory.getLogger(ClearCommand.class);
    /** 
     * @param args
     */
    @Override
    public void execute(String[] args){
        logger.trace("Команда clear начала своё выполнение");
        if (args.length > 0){
            logger.warn("Не переданы аргументы команде clear");
            System.out.println("Ошибка: Команда clear не принимает аргументы");
            return;
        }
          collectionManager.getCollection().clear();
        logger.trace("Команда clear закончила своё выполнение");
    };
    public ClearCommand(String name, String description, CollectionManager collectionManager){
        super(name, description);
        this.collectionManager = collectionManager;
    }
}