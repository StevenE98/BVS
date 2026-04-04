package com.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import com.example.tcp.Tcp;
import com.example.udp.Udp;

public class App {

    public static void main(String[] args) {

        String mode = System.getenv("MODE");
        String operation = null;
        boolean isContainer = true;

        if (System.getenv("MODE") == null) {
            envVarInfo();
            mode = getUserSelection("Choose Protocol to be debuged", new String[] { "TCP", "UDP" });
            operation = getUserSelection("Choose the operation it should be performed", new String[] { "ADD", "SUBTRACT", "DOUBLE", "HALF"});
            isContainer = false;
        }

        ProtocolSettings settings = new ProtocolSettings(isContainer, operation);

        if (mode.equals("UDP")) {
            new Udp(settings).start();
        } else if (mode.equals("TCP")) {
            new Tcp(settings).start();
        } else {
            envVarInfo();
        }

    }

    private static String getUserSelection(String message, String[] choices) {

        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));

        while (true) {

            try {
                System.out.println(message);
                System.out.println("Select the desired value by number, e.g.: 1");

                int counter = 1;

                for (String choice : choices) {
                    System.out.println(counter++ + ". " + choice);
                }

                int userChoice = Integer.parseInt(r.readLine().trim()) - 1;

                if (userChoice >= 0 && userChoice <= choices.length - 1) {
                    return choices[userChoice];
                }

                System.out.println("Given value is not a number from 1 to " + choices.length + ". Try again.\n");

            } catch (Exception e) {
                // TODO Auto-generated catch block
                System.out.println("Given value is not a number. Try again.\n");
            }

        }
    }

    public static void envVarInfo() {
        System.out.print(
                """
                        \n
                        For the correct working of this app on containers, the following environmental variables are necessary
                        - MODE=UDP/TCP                          (protocol to be used)
                        - OPERATION=ADD/SUBTRACT/DOUBLE/HALF    (operation to be performed)
                        - NEXT_HOST=C2/C3/H                     (message destination. H stands for "Host")
                        - RECEIVE_PORT=8080                     (docker internally was set to 8080)
                        - SEND_PORT=8080/9001                   (8080 for C1 and C2, 9001 for C3)
                        - HOST_OS=linux/macos/windows           (For C3 only, used to correctly communicate with the host's netcat server)
                        Note: using the netcat package, messages can be sent and received as follows:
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
