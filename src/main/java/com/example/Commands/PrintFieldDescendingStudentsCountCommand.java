package com.example.Commands;

import java.util.Collections;
import java.util.List;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import com.example.Models.StudyGroup;
import com.example.Utilities.WrapperForCollection;

public class PrintFieldDescendingStudentsCountCommand extends Command{
    private final WrapperForCollection wrapper;
    private static final Logger logger = LoggerFactory.getLogger(PrintFieldDescendingStudentsCountCommand.class);
    /** 
     * @param args
     */
    @Override
    public void execute(String[] args){
        logger.trace("Команда printField начала свою работу");
        if (args.length > 0){
            logger.warn("Команде printField передано некорректное количество аргументов");
            System.out.println("Ошибка: Команда printFieldDescendingStudentsCount не принимает аргументы");
            return;
        }

        List<StudyGroup> groups = wrapper.getGroups();
        Collections.sort(groups);
        Collections.reverse(groups);
        for (StudyGroup g : groups){
            System.out.println(g.getStudentsCount());
        }
        Collections.sort(groups);
        logger.trace("Команда printField начала свою работу");

    }
    public PrintFieldDescendingStudentsCountCommand(String name, String description, WrapperForCollection wrapper){
        super(name, description);
        this.wrapper = wrapper;
    }
}
