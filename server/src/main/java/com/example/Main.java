package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.JSON_RPC.ServerJsonRpc;
import com.example.Websocket.WsServer;

@SpringBootApplication
public class Main {

	public static void main(String[] args) {

		Thread restApi = new Thread() {
			@Override
			public void run(){
				SpringApplication.run(Main.class, args);
			}
		};

		Thread jsonRpcServer = new Thread(){
			@Override
			public void run(){
    			new ServerJsonRpc().start();
			}
		};

		Thread wsServer = new Thread(){
			@Override
			public void run(){
            	new WsServer().start();
			}
		};
		
        restApi.setName("thread-rest");
        jsonRpcServer.setName("thread-jsonrpc");
        wsServer.setName("thread-websocket");

        restApi.start();
        jsonRpcServer.start();
        wsServer.start();

	}

}
