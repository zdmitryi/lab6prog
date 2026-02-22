package com.example.Commands;

import com.example.Utilities.CollectionManager;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class InfoCommand extends Command{
    private final CollectionManager collectionManager;
    private static final Logger logger = LoggerFactory.getLogger(InfoCommand.class);
    /** 
     * @param args
     */
    @Override
    public void execute(String[] args){
        logger.trace("Команда info начала свою работу");
        if (args.length > 0){
            logger.warn("Команде info передано некорректное количество аргументов");
            System.out.println("Ошибка: Команда info не принимает аргументы");
            return;
        }
        System.out.println("Дата создания коллекции: " + collectionManager.getInitializationDate());
        System.out.println("Размер коллекции: " + collectionManager.getCollection().size());
        System.out.println("Класс объектов в коллекции: " + collectionManager.getCollection().iterator().next().getClass());
        logger.trace("Команда info закончила свою работу");

    };
    public InfoCommand(String name, String description, CollectionManager collectionManager){
        super(name, description);
        this.collectionManager = collectionManager;
    }
}