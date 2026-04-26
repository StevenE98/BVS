package com.example.DTOs.JSON_RPC;

public class JsonRpcRequestDto<T> {
    public String jsonrpc = "2.0";
    public String method;
    public T params;
    public Object id;

    public JsonRpcRequestDto(String method, T params, Object id){
        this.method = method;
        this.params = params;
        this.id = id;
    }
}

