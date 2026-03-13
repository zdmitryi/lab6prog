package com.example.Server.Commands;


import com.example.Common.CommandResponse;
import com.example.Common.Models.StudyGroup;
import com.example.Server.Utilities.CollectionManager;
import com.example.Server.Utilities.WrapperForCollection;

public class AddIfMinCommand extends Command {
    private final CollectionManager collectionManager;
    private final WrapperForCollection wrapper;
    @Override
    public CommandResponse execute(String[] args, StudyGroup group){
        wrapper.sort();
        if (group.compareTo(wrapper.getGroups().get(0)) < 0) {
            group.setId(collectionManager.getNextId());
            collectionManager.getCollection().add(group);
            collectionManager.updateWrapper(group);
            return new CommandResponse(0,"Группа успешно добавлена", true);
        } else return new CommandResponse(0,"Группа не была добавлена", true);
    }
    public AddIfMinCommand(String name, String description, int amount, boolean needsObject, boolean needsFile, boolean needsOnlyAdmin, CollectionManager collectionManager, WrapperForCollection wrapper){
        super(name, description, amount, needsObject, needsFile, needsOnlyAdmin);
        this.collectionManager = collectionManager;
        this.wrapper = wrapper;
        }

}
