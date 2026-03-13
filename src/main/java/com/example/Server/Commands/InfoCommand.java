package com.example.Server.Commands;

import com.example.Common.CommandResponse;
import com.example.Common.Models.StudyGroup;
import com.example.Server.Utilities.CollectionManager;


public class InfoCommand extends Command{
    private final CollectionManager collectionManager;
    /** 
     * @param args
     */
    @Override
    public CommandResponse execute(String[] args, StudyGroup group){
        String answer = "";
        answer = answer + "Дата создания коллекции: " + collectionManager.getInitializationDate() + "\n";
        answer = answer + "Размер коллекции: " + collectionManager.getCollection().size() + "\n";
        answer = answer + "Класс объектов в коллекции: " + collectionManager.getCollection().iterator().next().getClass() + "\n";
        return new CommandResponse(0, answer,false);

    };
    public InfoCommand(String name, String description, int amount, boolean needsObject, boolean needsFile, boolean needsOnlyAdmin, CollectionManager collectionManager){
        super(name, description, amount, needsObject, needsFile, needsOnlyAdmin);
        this.collectionManager = collectionManager;
    }
}