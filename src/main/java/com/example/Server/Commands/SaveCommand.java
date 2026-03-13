package com.example.Server.Commands;

import com.example.Common.CommandResponse;
import com.example.Common.Models.StudyGroup;
import com.example.Server.Utilities.CollectionManager;
import com.example.Server.Utilities.FileManager;

public class SaveCommand extends Command{
    private final CollectionManager collectionManager;
    private final FileManager fileManager;
    /** 
     * @param args
     */
    @Override
    public CommandResponse execute(String[] args, StudyGroup group){
        fileManager.saveCollection(collectionManager.getCollection());
        System.out.println("Коллекция успешно сохранена");
        return new CommandResponse(0,"",true);
    };
    public SaveCommand(String name, String description, int amount, boolean needsObject, boolean needsFile, boolean needsOnlyAdmin, CollectionManager collectionManager, FileManager fileManager){
        super(name, description, amount, needsObject, needsFile, needsOnlyAdmin);
        this.collectionManager = collectionManager;
        this.fileManager = fileManager;

    }
}