package com.example.Utilities;
import java.time.LocalDate;
import java.util.LinkedHashSet;

import com.example.Models.StudyGroup;

public class CollectionManager {
    private LinkedHashSet<StudyGroup> collection;
    private final LocalDate initializationDate = LocalDate.now();
    /** 
     * @return LinkedHashSet<StudyGroup>
     */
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
