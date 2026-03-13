package com.example.Server.Utilities;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import com.example.Common.Models.StudyGroup;
@XmlRootElement(name = "groups")
@XmlAccessorType(XmlAccessType.FIELD)

public class WrapperForCollection {
    @XmlElement(name = "group")
    private List<StudyGroup> groups = new ArrayList<>();
    public List<StudyGroup> getGroups() { return groups; }
    public void setGroups(List<StudyGroup> groups) { this.groups = groups; }
    public void sort() {Collections.sort(this.groups);}
}
