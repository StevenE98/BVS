package com.example.DTOs;

public class LimitRequestDTO {
    private long limit;

    public LimitRequestDTO(long limit) {
        this.limit = limit;
    }

    public long getLimit() {
        return limit;
    }
}
