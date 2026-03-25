package com.example.tcp;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class TcpClient {

    private Socket socket = null;
    // private DataInputStream input = null;
    private DataOutputStream output = null;

    public TcpClient(String addressToSend, int portToSend) {
        try {
            this.socket = new Socket(addressToSend, portToSend);
            output = new DataOutputStream(socket.getOutputStream());
        } catch (UnknownHostException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void sendMessage(String msg) {

        try {
            this.output.writeUTF(msg);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
