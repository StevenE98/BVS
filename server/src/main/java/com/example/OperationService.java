package com.example;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import com.example.DTOs.OperationDTO;
import com.example.DTOs.UserCostsDTO;
import com.example.Websocket.WsServer;

public class OperationService {
    private final Map<String, OperationDTO> operations = new ConcurrentHashMap<>();
    private final Map<UUID, UserCostsDTO> userCosts = new ConcurrentHashMap<>();

    private static OperationService operationService = null;

    public static OperationService getInstance(){
        if (operationService == null) {
            operationService = new OperationService();
        }

        return operationService;
    }

    private OperationService() {
        this.operations.put("+", new OperationDTO("+", 2, false));
        this.operations.put("-", new OperationDTO("-", 3, false));
        this.operations.put("*", new OperationDTO("*", 25, false));
        this.operations.put("/", new OperationDTO("/", 50, false));
        this.operations.put("!", new OperationDTO("!", 100, false));
        this.operations.put("^", new OperationDTO("^", 1150, false));
    }

    public Collection<OperationDTO> getOperations() {
        return this.operations.values();
    }

    public void addOperation(String name) {
        OperationDTO operationDTO = getOperation(name);
        this.operations.put(name, new OperationDTO(name, operationDTO.getCost(), false));
    }

    public void deprecateOperation(String name) {
        OperationDTO dto = getOperation(name);
        this.operations.remove(name);
        this.operations.put(name, new OperationDTO(name, dto.getCost(), true));
    }

    public long calculate(String operation, long a, long b, String stringUuid) {
        OperationDTO operationDto = getOperation(operation);

        if (operationDto.getDeprecated()) {
            throw new IllegalStateException("Operation " + operation + " is deprecated");
        }

        long result = 0;

        switch (operationDto.getName()) {
            case "+" -> result = Operations.addition(a, b);

            case "-" -> result = Operations.subtraction(a, b);

            case "*" -> result = Operations.multiplication(a, b);

            case "/" -> result = Operations.division(a, b);

            case "!" -> result = Operations.factorial(a);

            case "^" -> result = Operations.potentiation(a, b);

            default -> throw new IllegalArgumentException("Unknown Operation");
        }

        // Update user costs
        UserCostsDTO userCosts = getUserCostsDTO(stringUuid);
        long updatedCosts = operationDto.getCost() + userCosts.getCostCurrent();
        UserCostsDTO updatedUserCosts = new UserCostsDTO(userCosts.getUuid(), userCosts.getCostLimit(), updatedCosts);
        this.userCosts.put(userCosts.getUuid(), updatedUserCosts);

        if (updatedCosts >= userCosts.getCostLimit()) {
            try {
                WsServer.sendToAll("Kostenlimit " + userCosts.getCostLimit() + " erreicht! Aktuell: " + updatedCosts);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        return result;
    }

    public UserCostsDTO getUserCostsDTO(String stringUuid){
        UUID uuid = getUuidFromString(stringUuid);

        UserCostsDTO userCosts = this.userCosts.get(uuid);

        if (userCosts == null) {
            userCosts = new UserCostsDTO(uuid, 9999, 0); //Long.MAX_VALUE
            this.userCosts.put(uuid, userCosts);
        }

        return userCosts;
    }

    public void setUserCostsLimitForIp(String stringUuid, long limit){
        UserCostsDTO userCostsDTO = getUserCostsDTO(stringUuid);
        UserCostsDTO newUserCostsDTO = new UserCostsDTO(userCostsDTO.getUuid(), Math.abs(limit), userCostsDTO.getCostCurrent());
        this.userCosts.put(userCostsDTO.getUuid(), newUserCostsDTO);
    }

    private OperationDTO getOperation(String operationName) {
        OperationDTO operationDto = this.operations.get(operationName);

        if (operationDto == null) {
            throw new IllegalArgumentException("Operation not found/supported");
        }

        return operationDto;
    }

    public void setUserCosts(String stringUuid, long newValue){
        UserCostsDTO userCosts = getUserCostsDTO(stringUuid);
        UserCostsDTO newUserCosts = new UserCostsDTO(userCosts.getUuid(), userCosts.getCostLimit(), 0);
        this.userCosts.remove(userCosts.getUuid());
        this.userCosts.put(newUserCosts.getUuid(), newUserCosts);
    }

    private UUID getUuidFromString(String stringUuid){
        return UUID.fromString(stringUuid);
    }

}
