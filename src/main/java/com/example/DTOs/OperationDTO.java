package com.example.DTOs;

public class OperationDTO {
    private String name;
    private int cost;
    private boolean deprecated;

    public OperationDTO(String name, int cost, boolean deprecated){
        this.name = name;
        this.cost = cost;
        this.deprecated = deprecated;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return cost;
    }

    public boolean getDeprecated(){
        return deprecated;
    }
}
