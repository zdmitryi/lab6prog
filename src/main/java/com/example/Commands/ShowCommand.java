package com.example.Commands;

import com.example.Models.StudyGroup;
import com.example.Utilities.CollectionManager;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class ShowCommand extends Command{
    private final CollectionManager collectionManager;
    private static final Logger logger = LoggerFactory.getLogger(ShowCommand.class);
    /** 
     * @param args
     */
    @Override
    public void execute(String[] args){
        logger.trace("Команда show начала свою работу");
        if (args.length > 0){
            System.out.println("Ошибка: Команда show не принимает аргументы");
            logger.warn("Команде show передано некорректное количество аргументов");
            return;
        }
        for (StudyGroup g : collectionManager.getCollection()) System.out.println(g);
        logger.trace("Команда show закончила свою работу");
    };
    public ShowCommand(String name, String description, CollectionManager collectionManager){
        super(name, description);
        this.collectionManager = collectionManager;
    }
}