package com.example.Server.Utilities;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

import com.example.Common.Models.StudyGroup;

public class FileManager {
    private String nameOfFile;
    public void setNameOfFile(){
        System.out.println("Имя для файла можно настроить через переменную окружения FileNameForLab");
        if (System.getenv("FileNameForLab") == null || System.getenv("FileNameForLab").isEmpty()){
            System.out.println("Имя для файла не настроено, используется \"default.xml\" по умолчанию");
            nameOfFile = "default.xml";
        }
        System.out.printf("Сейчас оно: %s%n", System.getenv("FileNameForLab"));
        nameOfFile = System.getenv("FileNameForLab") + ".xml";
    }
    /** 
     * @return String
     */
    /** 
     * @return String
     */
    public String getNameOfFile(){
        return this.nameOfFile;
    }
    /** 
     * @param filename
     * @return LinkedHashSet<StudyGroup>
     */
    /** 
     * @param filename
     * @return LinkedHashSet<StudyGroup>
     */
    public LinkedHashSet<StudyGroup> loadCollection(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("Файл не найден");
            return new LinkedHashSet<>();
        }
        try {
            JAXBContext context = JAXBContext.newInstance(WrapperForCollection.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            WrapperForCollection wrapper = (WrapperForCollection) unmarshaller.unmarshal(file);
            LinkedHashSet<StudyGroup> collection = new LinkedHashSet<>(wrapper.getGroups());
            StudyGroup.setNextId(collection.size() + 1);
            return collection;
        } catch (JAXBException e) {
            System.out.println(e);
            return new LinkedHashSet<>();
        }
    }
    /** 
     * @param collection
     */
    /** 
     * @param collection
     */
    public void saveCollection(LinkedHashSet<StudyGroup> collection) {
        File file = new File(this.getNameOfFile());
        if (!file.exists()) {
            System.out.println("Файл не найден");
        }
        try {
            WrapperForCollection wrapper = new WrapperForCollection();
            wrapper.setGroups(new ArrayList<>(collection));
            JAXBContext context = JAXBContext.newInstance(WrapperForCollection.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.marshal(wrapper, file);

        } catch (JAXBException e) {
            System.out.println(e);
        }
    }
}
