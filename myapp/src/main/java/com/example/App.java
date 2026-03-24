package com.example;

import com.example.udp.Udp;
import com.example.tcp.Tcp;

public class App {

    public static void main(String[] args) {
        String mode = System.getenv("PROTOCOL");

        if (mode.equals("UDP")) {
            new Udp().start();
        }
        else if (mode.equals("TCP")){
            new Tcp().start();
        }
        else {
            System.out.print(
                """
                For the correct working of this app, the following environmental variables are necessary\n
                - MODE=UDP/TCP                          (protocol to be used)
                - OPERATION=ADD/SUBTRACT/DOUBLE/HALF    (operation to be performed)
                - CURRENT_CONTAINER=C1/C2/C3            (container name)
                - NEXT_HOST=C2/C3/H                     (container where the message should be sent. H stands for "Host")
                - RECEIVE_PORT=8080                     (docker internally was set to 8080)
                - SEND_ADDRESS=172.17.0.1               (this option is for C3, C1 and C2 will automatically use "localhost")
                - SEND_PORT=8080/9001                   (8080 for C1 and C2, 9001 for C3)
                """
            );
        }

        
    }

}
