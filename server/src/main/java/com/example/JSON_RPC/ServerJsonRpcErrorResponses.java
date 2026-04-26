package com.example.JSON_RPC;

import com.example.DTOs.JsonRpcErrorDTO;
import com.example.DTOs.JsonRpcResponseDTO;

public class ServerJsonRpcErrorResponses {

    public static JsonRpcResponseDTO parseError(Object id) {
        return new JsonRpcResponseDTO(new JsonRpcErrorDTO(-32700, "Parse error"), id);
    }

    public static JsonRpcResponseDTO invalidRequest(Object id){
        return new JsonRpcResponseDTO(new JsonRpcErrorDTO(-32600, "Invalid request"), id);
    }

    public static JsonRpcResponseDTO invalidRequestWrongVersion(Object id) {
        return new JsonRpcResponseDTO(new JsonRpcErrorDTO(-32600, "Invalid JSON-RPC version. Expected 2.0"), id);
    }
    
    public static JsonRpcResponseDTO methodNotFound(Object id){
        return new JsonRpcResponseDTO(new JsonRpcErrorDTO(-32601, "Method not found"), id);
    }

    public static JsonRpcResponseDTO invalidParams(Object id){
        return new JsonRpcResponseDTO(new JsonRpcErrorDTO(-32602, "Invalid params"), id);
    }

    public static JsonRpcResponseDTO internalError(Object id){
        return new JsonRpcResponseDTO(new JsonRpcErrorDTO(-32603, "Internal error"), id);
    }

    public static JsonRpcResponseDTO serverError(Object id){
        return new JsonRpcResponseDTO(new JsonRpcErrorDTO(-32000, "Server error"), id);
    }



}
