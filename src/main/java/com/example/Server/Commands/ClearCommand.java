package com.example.Server.Commands;

import com.example.Common.CommandResponse;
import com.example.Common.Models.StudyGroup;
import com.example.Server.Utilities.CollectionManager;

public class ClearCommand extends Command{
    private final CollectionManager collectionManager;
    /** 
     * @param args
     */
    @Override
    public CommandResponse execute(String[] args, StudyGroup group){
          collectionManager.getCollection().clear();
          collectionManager.getWrapper().getGroups().clear();
          return new CommandResponse(0,"Коллекция успешно очищена", true);
    }
    public ClearCommand(String name, String description, int amount, boolean needsObject, boolean needsFile, boolean needsOnlyAdmin, CollectionManager collectionManager){
        super(name, description, amount, needsObject, needsFile, needsOnlyAdmin);
        this.collectionManager = collectionManager;
    }
}