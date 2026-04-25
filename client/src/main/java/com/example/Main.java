package com.example;  



public class Main {
    public static void main(String[] args) {
    Thread rpcThread = new Thread(() -> {
        try {
            RpcClient.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    });
    rpcThread.setName("thread-rpcclient");
    rpcThread.start();
    }
}