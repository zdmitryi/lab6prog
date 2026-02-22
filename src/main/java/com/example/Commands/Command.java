package com.example.Commands;

public abstract class Command {
    private final String name;
    private final String description;

    /** 
     * @return String
     */
    public String getDescription() {
        return this.description;
    }
    /** 
     * @return String
     */
    public String getName(){
        return this.name;
    }
    /** 
     * @param name
     * @param description
     */
    /** 
     * @param name
     * @param description
     */
    public abstract void execute(String[] args);
    public Command(String name, String description){
        this.name = name;
        this.description = description;
        
    }
}
