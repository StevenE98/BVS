package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {

	public static void main(String[] args) {

		Thread restApi = new Thread() {
			public void run(){
				SpringApplication.run(Main.class, args);
			}
		};

		Thread jsonRpcServer = new Thread(){
			public void run(){

			}
		};

		//Thread websockethandler = new Thread () 
			//public void run () 

		

		
	}

}
