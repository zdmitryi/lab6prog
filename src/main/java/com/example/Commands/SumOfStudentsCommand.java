package com.example.Commands;

import com.example.Models.StudyGroup;
import com.example.Utilities.CollectionManager;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class SumOfStudentsCommand extends Command{
    private final CollectionManager collectionManager;
    private static final Logger logger = LoggerFactory.getLogger(SumOfStudentsCommand.class);
    /** 
     * @param args
     */
    @Override
    public void execute(String[] args){
        logger.trace("Команда sumOfStudents начала свою работу");
        if (args.length > 0){
            System.out.println("Ошибка: Команда sumOfStudents не принимает аргументы");
            logger.warn("Команде sumOfStudents передано некорректное количество аргументов");
            return;
        }
        int count = 0;
        for (StudyGroup g : collectionManager.getCollection()) count+=g.getStudentsCount();
        System.out.println(count);
        logger.trace("Команда sumOfStudents закончила свою работу");
    };
    public SumOfStudentsCommand(String name, String description, CollectionManager collectionManager){
        super(name, description);
        this.collectionManager = collectionManager;
    }
}
