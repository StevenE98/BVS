package com.example.DTOs;

import java.util.UUID;

public class UserCostsDTO {
    private final UUID uuid;
    private final long costLimit;
    private final long costCurrent;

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
}
