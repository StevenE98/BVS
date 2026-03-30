# BvS-a1

## Name
Aufgabe 01: Aufwärmübung Virtualisierung & Kommunikation

> Q1: Schreiben Sie ein Programm (myapp) in Sprachen Ihrer Wahl, das einen
UDP Socket aufmacht und auf Daten lauscht. Dieses Programm soll eine bestimmte ma-
thematische Funktion implementieren und die auf jede empfangene Byte durchf ̈uhren


> Q2: In diesem Schritt werden Sie einen Docker-Container erstellen, der das
Programm myapp ausführt. Erstellen Sie ein Dockerfile, das die notwendigen Schritte
zum Erstellen des Containers beschreibt. Stellen Sie sicher, dass der Container die
Konfigurationsparameter als Umgebungsvariablen akzeptiert.
Bauen Sie das Docker-Image mit dem Namen myapp image. Erstellen Sie ein Docker
Compose-File, der drei Containers (Namen C1, C2 und C3) aus dem Image startet.
Alle Containers sollen auf dem Port 8080 lauschen. Container C1 soll die Addition
durchf ̈uhren, C2 die Verdopplung und C3 die Subtraktion. Container C1 soll die Er-
gebnisse an C2 weiterleiten, C2 an C3 und C3 an den Host zur ̈uckgeben

A2: 

![container myapp_image](images/image-3.png)

![ncat -u localhost 9000](images/image-4.png)


> Q3:  Container C1 und C3 sollen jeweils sich ein Port mit dem Host teilen, damit
der Host mit den Containern kommunizieren kann. Der Host teilt sich port 9000 mit
C1 und 9001 mit C3. Container C2 soll nur mit C1 und C3 kommunizieren. Über die
geteilten Ports soll der Host mit C1 und C3 mit dem Host kommunizieren können.
Passen Sie das Docker Compose-File entsprechend an.
Schicken Sie nun Daten an C1 und  ̈uberprüfen Sie, ob die Ergebnisse korrekt sind.
Verwenden Sie nc um UDP-Pakete an C1 zu senden und die Ergebnisse von C3 zu
empfangen.

A3:

ncat -u localhost 9000:
![ncat -u localhost 9000](image-4.png)

Q4:  Ersetzen Sie die UDP-Sockets durch TCP-Sockets in Ihrem Programm. ̈Uberpr ̈ufen Sie, ob die Kommunikation zwischen den Containern und dem Host weiter-
hin funktioniert. Erstellen Sie ein neues Docker-Image mit dem Namen myapp tcp image
und verwenden Sie es in Ihrem Docker Compose-File.

![myapp_tcp_image](images/image.png)

![container status](images/image-2.png)

![ncat localhost 9000](images/image-1.png)


Q5:Beschreiben Sie kurz
•die Unterschiede zwischen der Verwendung von TCP und UDP in Ihrem Pro-
gramm in Bezug auf die Containerkommunikation und Start-up Verhalten.
•die Eignung von reinen TCP und UDP für verschiedene Anwendungsf ̈alle in verteilten Systemen.
•wie sich ein Serialisierungsformat (z.B. JSON, Protobuf) auf die Kommunikation
zwischen Containern in dieser Aufgabe auswirken wurde


A5: 
