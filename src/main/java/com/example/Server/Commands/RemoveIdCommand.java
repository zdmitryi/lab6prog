package com.example.Server.Commands;

import java.util.LinkedHashSet;
import java.util.stream.Stream;

import com.example.Common.CommandResponse;
import com.example.Common.Models.StudyGroup;
import com.example.Server.Utilities.CollectionManager;



public class RemoveIdCommand extends Command{
    private final CollectionManager collectionManager;
    /** 
     * @param args
     */
    @Override
    public CommandResponse execute(String[] args, StudyGroup group){
        int id;
        try {
        id = Integer.parseInt(args[0]);
        } catch (ArrayIndexOutOfBoundsException  | NumberFormatException e) {
            return new CommandResponse(0,"Некорректный ввод аргументов", false);
        }
        LinkedHashSet<StudyGroup> collection = collectionManager.getCollection();
        Stream<StudyGroup> groupStream = collection.stream();
        long count = groupStream.filter(g -> g.getId() == id)
                   .peek(g -> collection.remove(g))
                   .peek(g -> collectionManager.getWrapper().getGroups().remove(g))
                   .count();
        if (count == 1){
            return new CommandResponse(0,"Группа успешно удалена", true);
        } else {
            return new CommandResponse(0,"Группы с заданным ID не существует", true);
        }
    };
    public RemoveIdCommand(String name, String description, int amount, boolean needsObject, boolean needsFile, boolean needsOnlyAdmin, CollectionManager collectionManager){
        super(name, description, amount, needsObject, needsFile, needsOnlyAdmin);
        this.collectionManager = collectionManager;
    }
}
