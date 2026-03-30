package com.example;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import com.example.tcp.Tcp;
import com.example.udp.Udp;

public class App {

    public static void main(String[] args) {

        String mode = System.getenv("MODE");
        boolean isContainer = true;

        if (System.getenv("MODE") == null) {
            mode = chooseDebugMode();
            isContainer = false;
        }

        ProtocolSettings settings = new ProtocolSettings(isContainer);

        if (mode.equals("UDP")) {
            new Udp(settings).start();
        } 
        else if (mode.equals("TCP")) {
            new Tcp(settings).start();
        } 
        else {
            envVarInfo();
        }

    }

    public static String chooseDebugMode() {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));

        envVarInfo();

        while (true) {
            try {
                System.out.println("Choose Protocol to be debuged (TCP/UDP)");
                String s;


                s = r.readLine();

                switch (s.trim().toUpperCase()) {
                    case "TCP":
                        return "TCP";

                    case "UDP":
                        return "UDP";

                    default:
                        System.out.println("Please write either \"TCP\" or \"UDP\"");
                        break;
                }
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }
    }

    public static void envVarInfo() {
        System.out.print(
        """
        For the correct working of this app on containers, the following environmental variables are necessary\n
        - MODE=UDP/TCP                          (protocol to be used)
        - OPERATION=ADD/SUBTRACT/DOUBLE/HALF    (operation to be performed)
        - CURRENT_CONTAINER=C1/C2/C3            (container name)
        - NEXT_HOST=C2/C3/H                     (container where the message should be sent. H stands for "Host")
        - RECEIVE_PORT=8080                     (docker internally was set to 8080)
        - SEND_ADDRESS=172.17.0.1               (this option is for C3, C1 and C2 will automatically use "localhost")
        - SEND_PORT=8080/9001                   (8080 for C1 and C2, 9001 for C3)
        
        Note: using the netcat package, messages can be sent and received.
        UDP:
        - Sending: nc -u localhost 9000
        - Listening: nc -u -l -k 9001
        TCP:
        - Sending: nc localhost 9000
        - Listening: nc -l -k 9001
        \n
        """);
    }

}
