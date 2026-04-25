package com.example.JSON_RPC;

import java.util.Map;

import com.example.DTOs.JsonRpcErrorDTO;
import com.example.DTOs.JsonRpcRequestDTO;
import com.example.DTOs.JsonRpcResponseDTO;
import com.example.DTOs.JsonRpcUdpRequestDTO;
import com.example.OperationService;

public class JsonRpc {

    private int port = 8081;
    private String sendAddress = "localhost";
    private OperationService service = new OperationService();

    public void start() {
        JsonRpcUdpServer server = new JsonRpcUdpServer(this.port);

        while (true) {
            JsonRpcResponseDTO response = null;
            JsonRpcUdpRequestDTO allRequestData = server.getIncomingRequest();
            JsonRpcRequestDTO request = allRequestData.getRequestDto();
            
            JsonRpcUdpClient client = new JsonRpcUdpClient(
            allRequestData.getSenderAddress().getHostAddress(),
            allRequestData.getSenderPort());
            try {
                if (request.getJsonrpc() == null || !request.getJsonrpc().equals("2.0")) {
                    response = new JsonRpcResponseDTO(
                        new JsonRpcErrorDTO(-32600, "Invalid JSON-RPC version. Expected 2.0"),
                        request.getId());
                }
                else{
                    response = handleRequest(request, allRequestData.getSenderAddress().toString());
                }          

            } catch (Exception e) {
                e.printStackTrace();
                response = new JsonRpcResponseDTO(
                        new JsonRpcErrorDTO(-32603, e.getClass().getSimpleName()),
                        request.getId());
            }  
            
            client.sendResponse(response);
        }
    }

    private JsonRpcResponseDTO handleRequest(JsonRpcRequestDTO request, String ip){
        try {
            Map<String, Object> map = null;
            String operation = null;
            long a;
            long b;

            switch (request.getMethod()) {
                /**
                * Expected input example:
                * {
                *  "jsonrpc": "2.0", 
                *  "method": "getOperations", 
                *  "params": null, 
                *  "id": 3
                * }
                */
                case "getOperations":
                    return new JsonRpcResponseDTO(service.getOperations(), request);

                /**
                * Expected input examples:
                * (params = Map<String, Object>)
                * {
                *  "jsonrpc": "2.0", 
                *  "method": "calculate", 
                *  "params": {"operation": "-", "a": 23, "b": 42}, 
                *  "id": 3
                * }
                * 
                * OR
                * (params = List<Object>)
                * {
                *  "jsonrpc": "2.0", 
                *  "method": "calculate", 
                *  "params": ["-", 23, 42], 
                *  "id": 3
                * }
                */
                case "calculate":
                    map = (Map<String, Object>) request.getParams();

                    operation = (String) map.get("operation");
                    a = ((Number) map.get("a")).longValue();
                    b = ((Number) map.get("b")).longValue();


                    long result = service.calculate(operation, a, b, ip);

                    return new JsonRpcResponseDTO(result, request.getId());

                /**
                * Expected input example:
                * (params = Map<String, Object>)
                * {
                *  "jsonrpc": "2.0", 
                *  "method": "addOperation", 
                *  "params": {"operation": "-"}, 
                *  "id": 3
                * }
                * 
                * OR
                * (params = List<Object>)
                * {
                *  "jsonrpc": "2.0", 
                *  "method": "calculate", 
                *  "params": ["-"], 
                *  "id": 3
                * }
                */
                case "addOperation":
                    map = (Map<String, Object>) request.getParams();
                    operation = (String) map.get("operation");

                    service.addOperation((String) request.getParams());
                    return new JsonRpcResponseDTO(null, request.getId());

                /**
                * Expected input example:
                * (params = Map<String, Object>)
                * {
                *  "jsonrpc": "2.0", 
                *  "method": "deprecateOperation", 
                *  "params": {"operation": "-"}, 
                *  "id": 3
                * }
                * 
                * OR
                * (params = List<Object>)
                * Expected input example:
                * (params = Map<String, Object>)
                * {
                *  "jsonrpc": "2.0", 
                *  "method": "deprecateOperation", 
                *  "params": ["-"], 
                *  "id": 3
                * }
                */
                case "deprecateOperation":
                    map = (Map<String, Object>) request.getParams();    
                
                    service.deprecateOperation((String) map.get("operation"));
                    return new JsonRpcResponseDTO(null, request.getId());

                default:
                    throw new IllegalArgumentException(
                        "method \"" + request.getMethod() + "\" does not exist. Valid operations: getOperations, calculate, addOperation, deprecateOperation");

            }
                
            } catch (NullPointerException e) {
                return new JsonRpcResponseDTO(
                        new JsonRpcErrorDTO(-32602, "invalid parameters"),
                        request.getId());
            } 
        }

    } 


