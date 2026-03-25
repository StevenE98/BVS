package com.example.tcp;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class TcpClient {

    private Socket socket = null;
    private DataOutputStream output = null;
    

    public TcpClient(String addressToSend, int portToSend) {
    
        try{
            this.socket = new Socket(addressToSend, portToSend);
            this.output = new DataOutputStream(socket.getOutputStream());
            System.out.println("connected to: " + addressToSend + ":" + portToSend);
        } catch (IOException e){
            System.err.println("Connection failed: " + e.getMessage());
        }
    }

    public void sendMessage(String msg) {

        try {
            this.output.writeUTF(msg);
            this.output.flush();
        } catch (IOException e) {
            System.err.println("error while sending: " + e.getMessage());
        }

    }

}
