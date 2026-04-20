package com.example.REST;

import java.util.Collection;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.OperationService;
import com.example.DTOs.OperationDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/math")
public class OperationController {

    private final OperationService service;

    public OperationController(OperationService service) {
        this.service = service;
    }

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
    public long calculate(@RequestParam String operation, @RequestParam long a, @RequestParam long b, HttpServletRequest request) {
        return service.calculate(operation, a, b, request.getRemoteAddr());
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
    public long getTotalCost(HttpServletRequest request){
        String ip = request.getRemoteAddr();
        System.out.println(ip.toString());
        return service.getUserCostsDTO(ip.toString()).getCostCurrent();
    }

    @PostMapping("/reset-costs")
    public void resetCosts(HttpServletRequest request){
        String ip = request.getRemoteAddr();
        System.out.println(ip.toString());
        service.setUserCosts(ip.toString(), 0);
    }

}
