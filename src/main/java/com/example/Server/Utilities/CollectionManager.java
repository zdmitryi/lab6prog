package com.example.Server.Utilities;
import java.time.LocalDate;
import java.util.LinkedHashSet;

import com.example.Common.Models.StudyGroup;

public class CollectionManager {
    private LinkedHashSet<StudyGroup> collection;
    private WrapperForCollection wrapper;
    private final LocalDate initializationDate = LocalDate.now();
    /** 
     * @return LinkedHashSet<StudyGroup>
     */
    public int getNextId(){
        return collection.size()+1;
    }
    public void setWrapper(WrapperForCollection wrapper){
        this.wrapper = wrapper;
    }
    public WrapperForCollection getWrapper(){
        return this.wrapper;
    }
    public void updateWrapper(StudyGroup group){
        this.wrapper.getGroups().add(group);
    }
    public LinkedHashSet<StudyGroup> getCollection(){
        return this.collection;
    }
    /** 
     * @param collection
     */
    public void setCollection(LinkedHashSet<StudyGroup> collection){
        this.collection = collection;
    }
    /** 
     * @return LocalDate
     */
    public LocalDate getInitializationDate(){
        return this.initializationDate;
    }
}
