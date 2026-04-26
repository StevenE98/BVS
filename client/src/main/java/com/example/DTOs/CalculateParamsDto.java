package com.example.DTOs;

public class CalculateParamsDto {
    public String operation;
    public long a;
    public long b;
    public String uuid;

    public CalculateParamsDto(String operation, long a2, long b2, String uuid) {
        this.operation = operation;
        this.a = a2;
        this.b = b2;
        this.uuid = uuid;
    }
}
