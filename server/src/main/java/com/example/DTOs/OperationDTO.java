package com.example.DTOs;

public class OperationDTO {
    private final String name;
    private final int cost;
    private final boolean deprecated;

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
