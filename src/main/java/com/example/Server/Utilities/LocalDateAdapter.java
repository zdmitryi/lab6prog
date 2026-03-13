package com.example.Server.Utilities;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.xml.bind.annotation.adapters.XmlAdapter;
public class LocalDateAdapter extends XmlAdapter<String, LocalDate> {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;
    /** 
     * @param v
     * @return LocalDate
     */
    @Override
    public LocalDate unmarshal(String v) {
        return LocalDate.parse(v, formatter);
    }
    /** 
     * @param v
     * @return String
     */
    @Override
    public String marshal(LocalDate v) {
        return v.format(formatter);
    }
}