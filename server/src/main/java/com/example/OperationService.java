package com.example;

import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.DTOs.OperationDTO;
import com.example.DTOs.UserCostsDTO;
import com.example.Websocket.MyWebSocketHandler;

@Service
public class OperationService {
    private final Map<String, OperationDTO> operations = new HashMap<>();
    private final Map<UUID, UserCostsDTO> userCosts = new HashMap<>();

    public OperationService() {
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

    public long calculate(String operation, long a, long b, String ip) {
        OperationDTO operationDto = getOperation(operation);

        if (operationDto.getDeprecated()) {
            throw new IllegalStateException("Operation " + operation + " is deprecated");
        }

        long result = 0;

        switch (operationDto.getName()) {
            case "+":
                result = Operations.addition(a, b);
                break;

            case "-":
                result = Operations.subtraction(a, b);
                break;

            case "*":
                result = Operations.multiplication(a, b);
                break;

            case "/":
                result = Operations.division(a, b);
                break;

            case "!":
                result = Operations.factorial(a);
                break;

            case "^":
                result = Operations.potentiation(a, b);
                break;

            default:
                throw new IllegalArgumentException("Unknown Operation");
        }

        // Update user costs
        UserCostsDTO userCosts = getUserCostsDTO(ip);
        long updatedCosts = operationDto.getCost() + userCosts.getCostCurrent();
        UserCostsDTO updatedUserCosts = new UserCostsDTO(userCosts.getUuid(), userCosts.getCostLimit(), updatedCosts);
        this.userCosts.put(userCosts.getUuid(), updatedUserCosts);

        if (updatedCosts >= userCosts.getCostLimit()) {
            try {
                MyWebSocketHandler.sendToAll("Kostenlimit " + userCosts.getCostLimit() + " erreicht! Aktuell: " + updatedCosts);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        return result;
    }

    public UserCostsDTO getUserCostsDTO(String ip){
        UUID uuid = getUuidFromIp(ip);

        UserCostsDTO userCosts = this.userCosts.get(uuid);

        if (userCosts == null) {
            userCosts = new UserCostsDTO(uuid, Long.MAX_VALUE, 0);
            this.userCosts.put(uuid, userCosts);
        }

        return userCosts;
    }

    public void setUserCostsLimitForIp(String ip, long limit){
        UserCostsDTO userCostsDTO = getUserCostsDTO(ip);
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

    public void setUserCosts(String ip, long newValue){
        UserCostsDTO userCosts = getUserCostsDTO(ip);
        UserCostsDTO newUserCosts = new UserCostsDTO(userCosts.getUuid(), userCosts.getCostLimit(), 0);
        this.userCosts.remove(userCosts.getUuid());
        this.userCosts.put(newUserCosts.getUuid(), newUserCosts);
    }

    private UUID getUuidFromIp(String ip){
        return UUID.nameUUIDFromBytes(ip.getBytes(StandardCharsets.UTF_8));
    }

}
