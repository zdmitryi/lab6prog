package com.example.Server.Commands;

import java.util.LinkedHashSet;
import java.util.stream.Stream;

import com.example.Common.CommandResponse;
import com.example.Common.Models.StudyGroup;
import com.example.Server.Utilities.CollectionManager;


public class RemoveGreaterCommand extends Command {
    private final CollectionManager collectionManager;
    @Override
    public CommandResponse execute(String[] args, StudyGroup group){
        long counter;
        LinkedHashSet<StudyGroup> groups = collectionManager.getCollection();
        Stream<StudyGroup> groupStream = groups.stream();
        counter = groupStream.filter(a -> a.getName().compareToIgnoreCase(group.getName()) > 0)
                             .peek(g -> groups.remove(g))
                             .peek(g -> collectionManager.getWrapper().getGroups().remove(g))
                             .count();
        return new CommandResponse(0, "Удалено групп: " + counter, true);

    };
    
    public RemoveGreaterCommand(String name, String description, int amount, boolean needsObject, boolean needsFile, boolean needsOnlyAdmin, CollectionManager collectionManager){
        super(name, description, amount, needsObject, needsFile, needsOnlyAdmin);
        this.collectionManager = collectionManager;
    }
}
