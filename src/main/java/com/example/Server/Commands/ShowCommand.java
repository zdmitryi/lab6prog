package com.example.Server.Commands;

import java.util.stream.Stream;

import com.example.Common.CommandResponse;
import com.example.Common.Models.StudyGroup;
import com.example.Server.Utilities.CollectionManager;


public class ShowCommand extends Command{
    private final CollectionManager collectionManager;
    /** 
     * @param args
     */
    @Override
    public CommandResponse execute(String[] args, StudyGroup group){
        String answer;
        Stream<StudyGroup> groupStream = collectionManager.getCollection().stream();
        answer = groupStream
                            .sorted()
                            .map(g -> g.toString())
                            .reduce("", (a,b) -> a + b + "\n");
        return new CommandResponse(0,answer, true);
    };
    public ShowCommand(String name, String description, int amount, boolean needsObject, boolean needsFile, boolean needsOnlyAdmin, CollectionManager collectionManager){
        super(name, description, amount, needsObject, needsFile, needsOnlyAdmin);
        this.collectionManager = collectionManager;
    }
}