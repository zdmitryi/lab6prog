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

public class Console {
    private Scanner scanner = new Scanner(System.in);
    private boolean isRunning = true;
    private CommandManager commandManager;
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
     * @param prompt
     * @return String
     */
    public String readString(String prompt){
        while (true) {
        String s = scanner.nextLine().trim();
        if (!s.isBlank()){
            return s;
        }
        System.out.println("Некорректный ввод, попробуйте еще раз");
        System.out.print(prompt);
        }
    }

    /** 
     * @param prompt
     * @param names
     * @return String
     */
    public String readStringForEnum(String prompt, ArrayList<String> names){
        while (true) {
        String s = scanner.nextLine().trim();
        if (!s.isBlank()){
            return s;
        }
        System.out.println("Некорректный ввод, попробуйте еще раз");
        System.out.printf(prompt, names);
        }
    }

    /** 
     * @param prompt
     * @return String
     */
    public String readLine(String prompt) {
        while (true){
        String s = scanner.nextLine().trim();  
        if (!s.isBlank()) {
            return s;
        }  
        System.out.println("Некорректный ввод, попробуйте еще раз");
        System.out.print(prompt);
        }
    }
    /** 
     * @param prompt
     * @return int
     */
    public int readInt(String prompt){
        while (true){ 
        try {
            String s = scanner.nextLine().trim(); 
            if (s.isBlank()){
                System.out.println("Некорректный ввод, попробуйте еще раз");
                System.out.print(prompt);
                continue;
            }
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка, введите число");
            System.out.print(prompt);
        }
        }
    }
    /** 
     * @param prompt
     * @return double
     */
    public double readDouble(String prompt){
        while (true){ 
        try {
            String s = scanner.nextLine().trim(); 
            if (s.isBlank()){
                System.out.println("Некорректный ввод, попробуйте еще раз");
                System.out.print(prompt);
                continue;
            }
            s = s.replace(",", ".");
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка, введите число");
            System.out.print(prompt);
        }
        }
    }
    /** 
     * @param prompt
     * @return long
     */
    public long readLong(String prompt){
        while (true){ 
        try {
            String s = scanner.nextLine().trim(); 
            if (s.isBlank()){
                System.out.println("Некорректный ввод, попробуйте еще раз");
                System.out.print(prompt);
                continue;
            }
            return Long.parseLong(s);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка, введите число");
            System.out.print(prompt);


        }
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

        System.out.print("Введите название группы: ");
        String name = this.readLine("Введите название группы: ");

        double CoordX;
        while (true) {
            System.out.print("Введите координату группы по X, её значение должно быть меньше 225: ");
            double c = this.readDouble("Введите координату группы по X, её значение должно быть меньше 225: ");
            if (c <= 225){
                CoordX = c; 
                break; 
            }
            System.out.println("Неверный ввод, попробуйте еще раз");
        }

        System.out.print("Введите координату группы по Y: ");
        long CoordY = this.readLong("Введите координату группы по Y: ");

        Coordinates coordinates = new Coordinates(CoordX, CoordY);

        int amount;
        while (true){
            System.out.print("Введите количество человек в группе: ");
            int a = this.readInt("Введите количество человек в группе: ");
            if (a > 0){
                amount = a; 
                break; 
            }
            System.out.println("Неверный ввод, попробуйте еще раз");
        }

        
        int amountEx;
        while (true){
            System.out.print("Введите количество человек в группе, рекомендованных к отчислению: ");
            int a = this.readInt("Введите количество человек в группе, рекомендованных к отчислению: ");
            if (a > 0 && a <= amount){
                amountEx = a; 
                break; 
            }
            System.out.println("Неверный ввод, попробуйте еще раз");
        }

        ArrayList<String> forms = new ArrayList<>();
        for (FormOfEducation f : FormOfEducation.values()) forms.add(f.name());
        String form = null;
        while (form == null) { 
            System.out.printf("Выберите форму обучения - %s: ", forms);
            String a = this.readStringForEnum("Выберите форму обучения - %s: ", forms);
            for (String e : forms){
                if (a.equals(e)) {
                    form = a;
                    break;
                }
            }
            if (form == null){
            System.out.println("Неверный ввод, попробуйте еще раз");
            }
        }
        FormOfEducation formEnum = FormOfEducation.valueOf(form);


        ArrayList<String> sems = new ArrayList<>();
        for (Semester f : Semester.values()) sems.add(f.name());
        String sem = null;
        while (sem == null) { 
            System.out.printf("Выберите семестр - %s: ", sems);
            String a = this.readStringForEnum("Выберите семестр - %s: ", sems);
            for (String e : sems){
                if (a.equals(e)) {
                    sem = a;
                    break;
                }
            }
            if (sem == null){
            System.out.println("Неверный ввод, попробуйте еще раз");
            }
        }
        Semester semEnum = Semester.valueOf(sem);

        Person admin = this.readPerson();

        StudyGroup group = new StudyGroup(name, coordinates, amount, amountEx, formEnum, semEnum, admin);

        return group;
    }

    public void readCommand(){
        String line = scanner.nextLine().trim();
        String[] parts = line.split("\\s+");
        String s = parts[0];
        String[] args = Arrays.copyOfRange(parts, 1, parts.length);
        HashMap<String, Command> map = commandManager.getListOfCommand();

        while (true){
        if (map.containsKey(s)) {
                try {
                Command c = map.get(s);
                c.execute(args);
                commandManager.addToHistory(c);
                return;
                } catch (IllegalArgumentException e) {
                    System.out.println(e);
                    return;
                }
        }
        System.out.println("Неверный ввод, попробуйте еще раз");
        return;
    }
    }

    /** 
     * @return Person
     */
    public Person readPerson(){
        System.out.print("Введите имя админа: ");
        String adminName = this.readLine("Введите имя админа: ");
        Double weight = null;
        System.out.print("Введите вес админа: ");
        while (true){ 
            try {
                String s = scanner.nextLine().trim();
                if (s.isBlank()){
                    weight = null;
                    break;
                }
                s = s.replace(",", ".");
                weight = Double.parseDouble(s);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка, введите число");
                System.out.print("Введите вес админа: ");
            }
        }

        ArrayList<String> eyeColors = new ArrayList<>();
        for (Color c : Color.values()) eyeColors.add(c.name());
        String eyeColorStr = null;
        Color eyeColorEnum = null;
        while (eyeColorEnum == null) { 
            System.out.printf("Выберите цвет глаз - %s: ", eyeColors);
            String a = this.readStringForEnum("Выберите цвет глаз - %s: ", eyeColors);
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
                System.out.println("Неверный ввод, попробуйте еще раз");

            }
        }

        ArrayList<String> hairColors = new ArrayList<>();
        for (Color f : Color.values()) hairColors.add(f.name());
        String hairColor = null;
        while (hairColor == null) { 
            System.out.printf("Выберите цвет волос - %s: ", hairColors);
            String a = this.readStringForEnum("Выберите цвет волос - %s: ", hairColors);
            for (String e : hairColors){
                if (a.equals(e)) {
                    hairColor = a;
                    break;
                }
            }
            if (hairColor == null){
            System.out.println("Неверный ввод, попробуйте еще раз");
            }
        }
        Color hairColorEnum = Color.valueOf(hairColor);

        ArrayList<String> nationalities = new ArrayList<>();
        for (Country f : Country.values()) nationalities.add(f.name());
        String country = null;
        while (country == null) { 
            System.out.printf("Выберите национальность админа - %s: ", nationalities);
            String a = this.readStringForEnum("Выберите национальность админа - %s: ", nationalities);
            for (String e : nationalities){
                if (a.equals(e)) {
                    country = a;
                    break;
                }
            }
            if (country == null){
            System.out.println("Неверный ввод, попробуйте еще раз");
            }
        }
        Country countryEnum = Country.valueOf(country);

        System.out.print("Введите локацию админа по X: ");
        long LocX = this.readLong("Введите локацию админа по X: ");

        System.out.print("Введите локацию админа по Y: ");
        long LocY = this.readLong("Введите локацию админа по Y: ");

        System.out.print("Введите локацию админа по Z: ");
        long LocZ = this.readLong("Введите локация админа по Z: ");

        System.out.print("Введите название локации админа: ");
        String LocName = this.getScanner().nextLine();

        Location location = new Location(LocX, LocY, LocZ, LocName);

        Person admin = new Person(adminName, weight, eyeColorEnum, hairColorEnum, countryEnum, location);

        return admin;
    }
    
}
