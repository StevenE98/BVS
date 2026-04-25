package com.example.DTOs;

import java.util.UUID;

public class UserCostsDTO {
    private UUID uuid;
    private long costLimit;
    private long costCurrent;

    public UserCostsDTO(UUID uuid, long costLimit, long costCurrent){
        this.uuid = uuid;
        this.costLimit = costLimit;
        this.costCurrent =  costCurrent;
    }

    public UUID getUuid() {
        return uuid;
    }

    public long getCostLimit() {
        return costLimit;
    }

    public long getCostCurrent() {
        return costCurrent;
    }

    public void setcostCurrent(int a){
        this.costCurrent = a;
    }
}
