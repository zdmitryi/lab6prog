package com.example.Server.Commands;




import com.example.Common.CommandResponse;
import com.example.Common.Models.StudyGroup;
import com.example.Server.Utilities.CollectionManager;



public class AddCommand extends Command{
    private final CollectionManager collectionManager;
    @Override
    public CommandResponse execute(String[] args, StudyGroup group){
        group.setId(collectionManager.getNextId());
        collectionManager.getCollection().add(group);
        collectionManager.updateWrapper(group);
        return new CommandResponse(0,"Группа успешно добавлена", true);
    }
    
    public AddCommand(String name, String description, int amount, boolean needsObject, boolean needsFile, boolean needsOnlyAdmin, CollectionManager collectionManager){
        super(name, description, amount, needsObject, needsFile, needsOnlyAdmin);
        this.collectionManager = collectionManager;
        }

}
