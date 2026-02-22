package com.example.Commands;

import com.example.Models.StudyGroup;
import com.example.Utilities.CollectionManager;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class RemoveIdCommand extends Command{
    private final CollectionManager collectionManager;
    private static final Logger logger = LoggerFactory.getLogger(RemoveIdCommand.class);
    /** 
     * @param args
     */
    @Override
    public void execute(String[] args){
        logger.trace("Команда removeId начала свою работу");
        if (args.length != 1){
            System.out.println("Ошибка: Команда removeById принимает один аргумент");
            logger.warn("Команде removeId передано некорректное количество аргументов");
            return;
        }
        int id;
        try {
        id = Integer.parseInt(args[0]);
        } catch (ArrayIndexOutOfBoundsException  | NumberFormatException e) {
            System.out.println("Некорректный ввод аргументов");
            logger.warn("Команде removeId передано некорректное количество аргументов");
            return;
        }

        for (StudyGroup g : collectionManager.getCollection()){
            if (g.getId() == id) collectionManager.getCollection().remove(g);
        }
        logger.trace("Команда removeId закончила свою работу");
    };
    public RemoveIdCommand(String name, String description, CollectionManager collectionManager){
        super(name, description);
        this.collectionManager = collectionManager;
    }
}
