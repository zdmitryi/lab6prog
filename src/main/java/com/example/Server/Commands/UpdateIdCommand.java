package com.example.Server.Commands;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;

import com.example.Common.CommandResponse;
import com.example.Common.Models.StudyGroup;
import com.example.Server.Utilities.CollectionManager;



public class UpdateIdCommand extends Command{
    private final CollectionManager collectionManager;

    @Override
    public CommandResponse execute(String[] args, StudyGroup group){
        int id;
        
        try {
        id = Integer.parseInt(args[0]);
        } catch (ArrayIndexOutOfBoundsException  | NumberFormatException e) {
            return new CommandResponse(0,"Некорректный ввод аргументов", false);
        }

        LinkedHashSet<StudyGroup> collection = collectionManager.getCollection();
        
        List<StudyGroup> toUpdate = collection.stream()
                                              .filter(g -> g.getId() == id)
                                              .collect(Collectors.toList());
        if (!toUpdate.isEmpty()) {
            collection.removeAll(toUpdate);
            collectionManager.getWrapper().getGroups().removeAll(toUpdate);
            group.setId(id);
            collectionManager.getWrapper().getGroups().add(group);
            collection.add(group);
            return new CommandResponse(0,"Группа успешно переопределена", true);
        }
        return new CommandResponse(0,"Группы с заданным ID не существует", false);
                
    };
    public UpdateIdCommand(String name, String description, int amount, boolean needsObject, boolean needsFile, boolean needsOnlyAdmin, CollectionManager collectionManager){
        super(name, description, amount, needsObject, needsFile, needsOnlyAdmin);
        this.collectionManager = collectionManager;
    }
}
