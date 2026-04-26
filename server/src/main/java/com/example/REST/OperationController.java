package com.example.REST;

import java.util.Collection;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTOs.OperationDTO;
import com.example.OperationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

@RestController
@RequestMapping("/math")
public class OperationController {

    private final OperationService service = OperationService.getInstance();
    private final String uuid = UUID.nameUUIDFromBytes("4711".getBytes()).toString();

    @Operation(summary = ControllerDescriptions.getOperationsSummary)
    @GetMapping("/operations")
    public Collection<OperationDTO> getOperations() {
        return service.getOperations();
    }

    @Operation(summary = ControllerDescriptions.calculateSummary, description = ControllerDescriptions.calculateDescription, parameters = {
            @Parameter(name = "operation", description = "Math operator (+, -, *, /, !, ^)"),
            @Parameter(name = "a", description = "Left operand"),
            @Parameter(name = "b", description = "Right operand")
    })
    @GetMapping("/calculate")
    public long calculate(@RequestParam String operation, @RequestParam long a, @RequestParam long b) {
        return service.calculate(operation, a, b, uuid);
    }

    @Operation(summary = ControllerDescriptions.addOperationSummary, parameters = {
            @Parameter(name = "operation", description = "Math operator (+, -, *, /, !, ^)")
    })
    @PutMapping("/operation")
    public void addOperation(@RequestParam String operation) {
        service.addOperation(operation);
    }

    @Operation(summary = ControllerDescriptions.deprecateOperationSummary, description = ControllerDescriptions.deprecateOperationDescription, parameters = {
            @Parameter(name = "operation", description = "Math operator (+, -, *, /, !, ^)")
    })
    @DeleteMapping("/operation")
    public void deprecateOperation(@RequestParam String operation) {
        service.deprecateOperation(operation);
    }

    @GetMapping("/total-costs")
    public long getTotalCost(){
        return service.getUserCostsDTO(uuid).getCostCurrent();
    }

    @PostMapping("/reset-costs")
    public void resetCosts(){
        service.setUserCosts(uuid, 0);
    }

}
