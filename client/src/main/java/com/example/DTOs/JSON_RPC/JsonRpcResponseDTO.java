package com.example.DTOs.JSON_RPC;

/**
 * When a rpc call is made, the Server MUST reply with a Response, except for in
 * the case of Notifications. The Response is expressed as a single JSON Object,
 * with the following members:
 * 
 * jsonrpc
 * A String specifying the version of the JSON-RPC protocol. MUST be exactly
 * "2.0".
 * 
 * result
 * This member is REQUIRED on success.
 * This member MUST NOT exist if there was an error invoking the method.
 * The value of this member is determined by the method invoked on the Server.
 * 
 * error
 * This member is REQUIRED on error.
 * This member MUST NOT exist if there was no error triggered during invocation.
 * The value for this member MUST be an Object as defined in section 5.1.
 * 
 * id
 * This member is REQUIRED.
 * It MUST be the same as the value of the id member in the Request Object.
 * If there was an error in detecting the id in the Request object (e.g. Parse
 * error/Invalid Request), it MUST be Null.
 * 
 * Either the result member or error member MUST be included, but both members
 * MUST NOT be included.
 */

public class JsonRpcResponseDTO{
    private final String jsonrpc;
    private final Object result;
    private final JsonRpcErrorDTO error;
    private final Object id;

    public JsonRpcResponseDTO(Object result, Object id) {
        this.jsonrpc = "2.0";
        this.result = result;
        this.error = null;
        this.id = id;
    }

    public JsonRpcResponseDTO(JsonRpcErrorDTO error, Object id) {
        this.jsonrpc = "2.0";
        this.result = null;
        this.error = error;
        this.id = id;
    }

    public String getJsonrpc() {
        return jsonrpc;
    }

    public Object getResult() {
        return result;
    }

    public JsonRpcErrorDTO getError() {
        return error;
    }

    public Object getId() {
        return id;
    }
}
