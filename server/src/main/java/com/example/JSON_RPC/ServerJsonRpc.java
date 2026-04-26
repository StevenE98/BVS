package com.example.JSON_RPC;

import java.util.Map;

import com.example.DTOs.JsonRpcRequestDTO;
import com.example.DTOs.JsonRpcResponseDTO;
import com.example.DTOs.JsonRpcUdpRequestDTO;
import com.google.gson.JsonSyntaxException;
import com.example.OperationService;

public class ServerJsonRpc {

    private final int port = 8081;
    private OperationService service = OperationService.getInstance();

    public void start() {
        ServerJsonRpcReceive server = new ServerJsonRpcReceive(this.port);
        ServerJsonRpcSend client = null;

        while (true) {
            JsonRpcResponseDTO response = null;
            JsonRpcUdpRequestDTO allRequestData = null;
            JsonRpcRequestDTO request = null;

            try {
                allRequestData = server.getIncomingRequest();
                request = allRequestData.getRequestDto();

                if (request == null) {
                    response = ServerJsonRpcErrorResponses.parseError(null);
                } else {
                    client = new ServerJsonRpcSend(
                            allRequestData.getSenderAddress().getHostAddress(),
                            allRequestData.getSenderPort());

                    if (request.getJsonrpc() == null || !request.getJsonrpc().equals("2.0")) {
                        response = ServerJsonRpcErrorResponses.invalidRequestWrongVersion(request.getId());
                    } else {
                        response = handleRequest(request);
                    }
                }

            } catch (JsonSyntaxException e) {
                Object id = (request == null) ? null : request.getId();
                response = ServerJsonRpcErrorResponses.parseError(id);
            } catch (Exception e) {
                response = ServerJsonRpcErrorResponses.internalError(request.getId());
            }

            client.sendResponse(response);
        }
    }

    private JsonRpcResponseDTO handleRequest(JsonRpcRequestDTO request) {
        try {
            Map<String, Object> map = null;
            String operation = null;
            long a;
            long b;
            String stringUuid;


            switch (request.getMethod()) {

                case "getOperations" -> {
                    return new JsonRpcResponseDTO(service.getOperations(), request);
                }

                case "calculate" -> {
                    map = (Map<String, Object>) request.getParams();

                    operation = (String) map.get("operation");
                    a = ((Number) map.get("a")).longValue();
                    b = ((Number) map.get("b")).longValue();
                    stringUuid = (String) map.get("uuid");
                    long result = 0;

                    try {
                        result = service.calculate(operation, a, b, stringUuid);
                    } catch (IllegalArgumentException e) {
                        return ServerJsonRpcErrorResponses.methodNotFound(request.getId());
                    }

                    return new JsonRpcResponseDTO(result, request.getId());
                }

                case "addOperation" -> {
                    map = (Map<String, Object>) request.getParams();
                    operation = (String) map.get("operation");

                    service.addOperation((String) request.getParams());
                    return new JsonRpcResponseDTO(null, request.getId());
                }

                case "deprecateOperation" -> {
                    map = (Map<String, Object>) request.getParams();

                    service.deprecateOperation((String) map.get("operation"));
                    return new JsonRpcResponseDTO(null, request.getId());
                }

                default -> {
                    return ServerJsonRpcErrorResponses.methodNotFound(request.getId());
                }

            }

        } catch (NullPointerException e) {
            return ServerJsonRpcErrorResponses.invalidParams(request.getId());
        }
    }

}
