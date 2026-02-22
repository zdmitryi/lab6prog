package com.example.Commands;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import com.example.Utilities.ConsoleForScript;

public class ExecuteScriptCommand extends Command {
    private final ConsoleForScript console;
    private ArrayList<String> openedFiles = new ArrayList<>();
    private static final Logger logger = LoggerFactory.getLogger(ExecuteScriptCommand.class);
    /** 
     * @param args
     */
    @Override
    public void execute(String[] args){
        logger.trace("Команда executeScript начала свою работу");
        if (args.length != 1){
            System.out.println("Ошибка: ExecuteScript принимает один агрумент");
            logger.warn("Команде executeScript передано некорректное количество аргументов");
            return;
        }
        String fileName = args[0];
        for (String n : openedFiles){
            if (fileName.equals(n)){
                logger.warn("Обнаружена бесконечная рекурсия");
                System.out.println("Найдена бесконечная рекурсия, принудительное завершение выполнения скрипта");
                return;
            }
        }
        openedFiles.add(fileName);

        try{
        Scanner scanner = new Scanner(new File(fileName));
        console.setScanner(scanner);
        AddCommand.setIsInScript(true);
        AddIfMinCommand.setIsInScript(true);
        RemoveGreaterCommand.setIsInScript(true);
        CountLessThanGroupAdminCommand.setIsInScript(true);
        UpdateIdCommand.setIsInScript(true);
        while (console.getScanner().hasNextLine()){
            console.readCommand();
        }
        AddCommand.setIsInScript(false);
        AddIfMinCommand.setIsInScript(false);
        RemoveGreaterCommand.setIsInScript(false);
        CountLessThanGroupAdminCommand.setIsInScript(false);
        UpdateIdCommand.setIsInScript(false);
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден" + fileName);
            openedFiles = new ArrayList<>();
            AddCommand.setIsInScript(false);
            AddIfMinCommand.setIsInScript(false);
            RemoveGreaterCommand.setIsInScript(false);
            CountLessThanGroupAdminCommand.setIsInScript(false);
            UpdateIdCommand.setIsInScript(false);

        }
        openedFiles = new ArrayList<>();
        logger.trace("Команда executeScript закончила свою работу");
    };
    public ExecuteScriptCommand(String name, String description, ConsoleForScript console){
        super(name, description);
        this.console = console;
    }
}
