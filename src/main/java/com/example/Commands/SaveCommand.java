package com.example.Commands;

import com.example.Utilities.CollectionManager;
import com.example.Utilities.FileManager;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class SaveCommand extends Command{
    private final CollectionManager collectionManager;
    private final FileManager fileManager;
    private static final Logger logger = LoggerFactory.getLogger(SaveCommand.class);
    /** 
     * @param args
     */
    @Override
    public void execute(String[] args){
        logger.trace("Команда save начала свою работу");
        if (args.length > 0){
            System.out.println("Ошибка: Команда save не принимает аргументы");
            logger.warn("Команде save передано некорректное количество аргументов");
            return;
        }
        fileManager.saveCollection(collectionManager.getCollection());
        System.out.println("Коллекция успешно сохранена");
        logger.trace("Команда save закончила свою работу");
    };
    public SaveCommand(String name, String description, CollectionManager collectionManager, FileManager fileManager){
        super(name, description);
        this.collectionManager = collectionManager;
        this.fileManager = fileManager;

    }
}