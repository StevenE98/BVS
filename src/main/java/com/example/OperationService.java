package com.example;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.DTOs.OperationDTO;

@Service
public class OperationService {
    private final Map<String, OperationDTO> operations = new HashMap<>();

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

    public long calculate(String operation, long a, long b) {
        OperationDTO operationDto = getOperation(operation);

        if (operationDto.getDeprecated()) {
            throw new IllegalStateException("Operation " + operation + " is deprecated");
        }

        switch (operationDto.getName()) {
            case "+":
                return Operations.addition(a, b);
            case "-":
                return Operations.subtraction(a, b);
            case "*":
                return Operations.multiplication(a, b);
            case "/":
                return Operations.division(a, b);
            case "!":
                return Operations.factorial(a);
            case "^":
                return Operations.potentiation(a, b);
            default:
                throw new IllegalArgumentException("Unknown Operation");
        }

    }
    //private OperationDTO getCost ()
    private OperationDTO getOperation(String operationName) {
        OperationDTO operationDto = this.operations.get(operationName);

        if (operationDto == null) {
            throw new IllegalArgumentException("Operation not found/supported");
        }

        return operationDto;
    }
}
