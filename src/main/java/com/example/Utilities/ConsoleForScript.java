package com.example.Utilities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

import com.example.Commands.Command;
import com.example.Enums.Color;
import com.example.Enums.Country;
import com.example.Enums.FormOfEducation;
import com.example.Enums.Semester;
import com.example.Models.Coordinates;
import com.example.Models.Location;
import com.example.Models.Person;
import com.example.Models.StudyGroup;

public class ConsoleForScript {
    private Scanner scanner;
    private boolean isRunning = true;
    private CommandManager commandManager;
    
    public ConsoleForScript(Scanner scanner) {
        this.scanner = scanner;
    }

    public ConsoleForScript() {}
    
    /** 
     * @return Scanner
     */
    public Scanner getScanner(){
        return this.scanner;
    }

    /** 
     * @param s
     */
    public void setScanner(Scanner s){
        this.scanner = s;
    }

    /** 
     * @param m
     */
    public void setCommandManager(CommandManager m){
        this.commandManager = m;
    }

    /** 
     * @return String
     */
    public String readString(){
        String s = scanner.nextLine().trim();
        if (!s.isBlank()){
            return s;
        }
        throw new IllegalArgumentException("Неправильный формат данных");
    }

    /** 
     * @param names
     * @return String
     */
    public String readStringForEnum(ArrayList<String> names){
        String s = scanner.nextLine().trim();
        if (!s.isBlank()){
            return s;
        }
        throw new IllegalArgumentException("Неправильный формат данных");
    }

    /** 
     * @return String
     */
    public String readLine() {
        String s = scanner.nextLine().trim();  
        if (!s.isBlank()) {
            return s;
        }  
        throw new IllegalArgumentException("Неправильный формат данных");
    }
    
    /** 
     * @return int
     */
    public int readInt(){
        try {
            String s = scanner.nextLine().trim(); 
            if (s.isBlank()){
                throw new IllegalArgumentException("Неправильный формат данных");
            }
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Неправильный формат данных");
        }
    }
    
    /** 
     * @return double
     */
    public double readDouble(){
        try {
            String s = scanner.nextLine().trim(); 
            if (s.isBlank()){
                throw new IllegalArgumentException("Неправильный формат данных");
            }
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Неправильный формат данных");
        }
    }
    
    /** 
     * @return long
     */
    public long readLong(){
        try {
            String s = scanner.nextLine().trim(); 
            if (s.isBlank()){
                throw new IllegalArgumentException("Неправильный формат данных");
            }
            return Long.parseLong(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Неправильный формат данных");
        }
    }

    /** 
     * @return boolean
     */
    public boolean isRunning(){
        return this.isRunning;
    }

    /** 
     * @param b
     */
    public void setIsRunning(boolean b){
        this.isRunning = b;
    }

    /** 
     * @return StudyGroup
     */
    public StudyGroup createGroup(){

        String name = this.readLine();

        double CoordX;
        while (true) {
            double c = this.readDouble();
            if (c <= 225){
                CoordX = c; 
                break; 
            }
            throw new IllegalArgumentException("Неправильный формат данных");
        }

        long CoordY = this.readLong();

        Coordinates coordinates = new Coordinates(CoordX, CoordY);

        int amount;
        while (true){
            int a = this.readInt();
            if (a > 0){
                amount = a; 
                break; 
            }
            throw new IllegalArgumentException("Неправильный формат данных");
        }

        
        int amountEx;
        while (true){
            int a = this.readInt();
            if (a > 0 && a <= amount){
                amountEx = a; 
                break; 
            }
            throw new IllegalArgumentException("Неправильный формат данных");
        }

        ArrayList<String> forms = new ArrayList<>();
        for (FormOfEducation f : FormOfEducation.values()) forms.add(f.name());
        String form = null;
        while (form == null) { 
            String a = this.readStringForEnum(forms);
            for (String e : forms){
                if (a.equals(e)) {
                    form = a;
                    break;
                }
            }
            if (form == null){
                throw new IllegalArgumentException("Неправильный формат данных");
            }
        }
        FormOfEducation formEnum = FormOfEducation.valueOf(form);


        ArrayList<String> sems = new ArrayList<>();
        for (Semester f : Semester.values()) sems.add(f.name());
        String sem = null;
        while (sem == null) { 
            String a = this.readStringForEnum(sems);
            for (String e : sems){
                if (a.equals(e)) {
                    sem = a;
                    break;
                }
            }
            if (sem == null){
                throw new IllegalArgumentException("Неправильный формат данных");
            }
        }
        Semester semEnum = Semester.valueOf(sem);

        Person admin = this.readPerson();

        StudyGroup group = new StudyGroup(name, coordinates, amount, amountEx, formEnum, semEnum, admin);

        return group;
    }

    public void readCommand(){
        String line = scanner.nextLine().trim();
        if (line.isBlank()){
            return;
        }
        String[] parts = line.split("\\s+");
        String s = parts[0];
        String[] args = Arrays.copyOfRange(parts, 1, parts.length);
        HashMap<String, Command> map = commandManager.getListOfCommand();

        while (true){
            if (map.containsKey(s)){
                    Command c = map.get(s);
                    c.execute(args);
                    commandManager.addToHistory(c);
                    return;
                }
            System.out.println("Неверный ввод, попробуйте еще раз");
            return;
            }
    }

    /** 
     * @return Person
     */
    public Person readPerson(){
        String adminName = this.readLine();
        Double weight = null;
        try {
            String s = scanner.nextLine().trim();
            if (s.isBlank()){
                weight = null;
            } else {
                weight = Double.parseDouble(s);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Неправильный формат данных");
        }

        ArrayList<String> eyeColors = new ArrayList<>();
        for (Color c : Color.values()) eyeColors.add(c.name());
        String eyeColorStr = null;
        Color eyeColorEnum = null;
        while (eyeColorEnum == null) { 
            String a = this.readStringForEnum(eyeColors);
            if (a.isBlank()) {
                break;
            }
            for (String e : eyeColors){
                if (a.equals(e)) {
                    eyeColorStr = a;
                    break;
                }
            }
            if (eyeColorStr != null) {
                eyeColorEnum = Color.valueOf(eyeColorStr);
            } else {
                throw new IllegalArgumentException("Неправильный формат данных");
            }
        }

        ArrayList<String> hairColors = new ArrayList<>();
        for (Color f : Color.values()) hairColors.add(f.name());
        String hairColor = null;
        while (hairColor == null) { 
            String a = this.readStringForEnum(hairColors);
            for (String e : hairColors){
                if (a.equals(e)) {
                    hairColor = a;
                    break;
                }
            }
            if (hairColor == null){
                throw new IllegalArgumentException("Неправильный формат данных");
            }
        }
        Color hairColorEnum = Color.valueOf(hairColor);

        ArrayList<String> nationalities = new ArrayList<>();
        for (Country f : Country.values()) nationalities.add(f.name());
        String country = null;
        while (country == null) { 
            String a = this.readStringForEnum(nationalities);
            for (String e : nationalities){
                if (a.equals(e)) {
                    country = a;
                    break;
                }
            }
            if (country == null){
                throw new IllegalArgumentException("Неправильный формат данных");
            }
        }
        Country countryEnum = Country.valueOf(country);

        long LocX = this.readLong();
        long LocY = this.readLong();
        long LocZ = this.readLong();
        String LocName = this.getScanner().nextLine();

        Location location = new Location(LocX, LocY, LocZ, LocName);

        Person admin = new Person(adminName, weight, eyeColorEnum, hairColorEnum, countryEnum, location);

        return admin;
    }
}