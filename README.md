# BvS-a1
## Abhängigkeiten
- Java 17
- Docker Desktop (Windows) oder das Docker-Paket (Linux)
- Maven 
- nmap (Windows) oder das netcat-Paket (Linux)

## Container-Umgebungsvariablen
Damit diese App auf Containern einwandfrei funktioniert, sind die folgenden Umgebungsvariablen erforderlich („/“ dient zur Trennung weiterer gültiger Argumente)
- ``MODE=UDP/TCP``                          (zu verwendendes Protokoll)
- ``OPERATION=ADD/SUBTRACT/DOUBLE/HALF``    (auszuführende Operation)
- ``NEXT_HOST=C2/C3/H``                     (Zieldestination der Nachricht. H steht für „Host“)
- ``RECEIVE_PORT=8080``                     (interner Port für Docker)
- ``SEND_PORT=8080/9001``                   (8080 für C1 und C2, 9001 für C3)
- ``HOST_OS=linux/macos/windows``           (Nur für C3, wird verwendet, um ordnungsgemäß mit dem Netcat-Server des Hosts zu kommunizieren)

## Vorbereitungen
Bevor dieses Programm ausgeführt wird, wird empfohlen, die Umgebungsvariable ``HOST_OS`` in der Datei ``docker-compose.yml`` anzupassen (z. B.: ``HOST_OS=windows``). Obwohl Code vorhanden ist, um das Betriebssystem des Hosts zu erkennen, funktioniert dieser manchmal nicht korrekt. Ohne diese Anpassung kann es vorkommen, dass der C3-Container keine korrekte Verbindung zum Netcat-Server des Hosts herstellen kann.

## Ausführung (Linux)

### UDP
1. Öffnen Sie drei Terminals und führen Sie die folgenden Befehle aus (in beliebiger Reihenfolge) ...
    - UDP-Client-Terminal: ``nc -u localhost 9000`` 
    - UDP-Server-Terminal: ``nc -u -l 9001``
    - Container-Terminal: ``./start_myapp_udp.sh``

2. Geben Sie einen numerischen Wert auf dem UDP-Client ein

3. Die Ergebnisse der Operation sollten auf dem UDP-Server-Terminal angezeigt werden. Informationen zu den durchgeführten Operationen sollten auf dem Container-Terminal angezeigt werden.

### TCP
1. Erstellen Sie 3 Terminals und führen Sie die folgenden Befehle **in der angegebenen Reihenfolge** aus ...
    1. TCP-Server-Terminal: ``nc -l 9001``
    2. Container-Terminal ``./start_myapp_tcp.sh``  (warte, bis keine Meldungen mehr auf dem Terminal angezeigt werden)
    3. TCP-Client-Terminal: ``nc localhost 9000``

2. Geben Sie einen numerischen Wert auf dem TCP-Client ein

3. Die Ergebnisse der Operation sollten auf dem TCP-Server-Terminal angezeigt werden. Informationen zu den durchgeführten Operationen sollten auf dem Container-Terminal angezeigt werden.

## Ausführung (Windows)

### UDP
1. Öffnen Sie drei Terminalfenster (cmd/ps) und führen Sie die folgenden Befehle aus...
    - zum Senden von Nachrichten: ``nc -u localhost 9000`` 
    - zum Empfangen von Nachrichten: ``nc -u -l 9001``
    - zum Ausführen der Container: <br>
        ``cd myapp``<br>
        ``mvn clean package`` (Java-Projekt kompilieren) <br>
        ``cd ..`` <br>
        ``docker compose down`` (falls die Container bereits vorhanden sind) <br>
        ``docker compose build`` <br>
        ``docker compose up`` <br>

2. Geben Sie einen numerischen Wert auf dem UDP-Client ein

3. Die Ergebnisse der Operation sollten auf dem UDP-Server-Terminal angezeigt werden. Informationen zu den durchgeführten Operationen sollten auf dem Container-Terminal angezeigt werden.

### TCP
1. Erstellen Sie 3 Terminals (cmd/ps) und führen Sie die folgenden Befehle **in der angegebenen Reihenfolge** aus ...
    1. TCP-Server-Terminal: ``nc -l 9001``
    2. Container-Terminal: <br>
    ``cd myapp``<br>
    ``mvn clean package`` (Java-Projekt kompilieren) <br>
    ``cd ..`` <br>
    ``docker compose -f docker-compose.yml -f docker-compose.tcp.yml down``<br>
    ``docker compose -f docker-compose.yml -f docker-compose.tcp.yml build`` <br>
    ``docker compose -f docker-compose.yml -f docker-compose.tcp.yml up``<br> 
    (warte, bis keine Meldungen mehr auf dem Terminal angezeigt werden)
    3. TCP-Client-Terminal: ``nc localhost 9000``

2. Geben Sie einen numerischen Wert auf dem TCP-Client ein

3. Die Ergebnisse der Operation sollten auf dem TCP-Server-Terminal angezeigt werden. Informationen zu den durchgeführten Operationen sollten auf dem Container-Terminal angezeigt werden.

# Aufgaben

Aufgabe 01: Aufwärmübung Virtualisierung & Kommunikation

> Q1: Schreiben Sie ein Programm (myapp) in Sprachen Ihrer Wahl, das einen UDP Socket aufmacht und auf Daten lauscht. Dieses Programm soll eine bestimmte mathematische Funktion implementieren und die auf jede empfangene Byte durchf ̈uhren

> Q2: In diesem Schritt werden Sie einen Docker-Container erstellen, der das Programm myapp ausführt. Erstellen Sie ein Dockerfile, das die notwendigen Schritte zum Erstellen des Containers beschreibt. Stellen Sie sicher, dass der Container die Konfigurationsparameter als Umgebungsvariablen akzeptiert. Bauen Sie das Docker-Image mit dem Namen myapp image. Erstellen Sie ein Docker Compose-File, der drei Containers (Namen C1, C2 und C3) aus dem Image startet. Alle Containers sollen auf dem Port 8080 lauschen. Container C1 soll die Addition durchführen, C2 die Verdopplung und C3 die Subtraktion. Container C1 soll die Ergebnisse an C2 weiterleiten, C2 an C3 und C3 an den Host zurückgeben

A2: 
![container myapp_image](images/image-3.png)
![ncat -u localhost 9000](images/image-4.png)

> Q3:  Container C1 und C3 sollen jeweils sich ein Port mit dem Host teilen, damit der Host mit den Containern kommunizieren kann. Der Host teilt sich port 9000 mit C1 und 9001 mit C3. Container C2 soll nur mit C1 und C3 kommunizieren. Über die geteilten Ports soll der Host mit C1 und C3 mit dem Host kommunizieren können. Passen Sie das Docker Compose-File entsprechend an. Schicken Sie nun Daten an C1 und überprüfen Sie, ob die Ergebnisse korrekt sind. Verwenden Sie nc um UDP-Pakete an C1 zu senden und die Ergebnisse von C3 zu empfangen.

A3:
ncat -u localhost 9000:
![ncat -u localhost 9000](images/image-4.png)

> Q4: Ersetzen Sie die UDP-Sockets durch TCP-Sockets in Ihrem Programm. Überprüfen Sie, ob die Kommunikation zwischen den Containern und dem Host weiterhin funktioniert. Erstellen Sie ein neues Docker-Image mit dem Namen myapp tcp image und verwenden Sie es in Ihrem Docker Compose-File.

![myapp_tcp_image](images/image.png)
![container status](images/image-2.png)
![ncat localhost 9000](images/image-1.png)

> Q5: Beschreiben Sie kurz 
> 1. die Unterschiede zwischen der Verwendung von TCP und UDP in Ihrem Programm in Bezug auf die Containerkommunikation und Start-up Verhalten.
1. Die Unterschiede zwischen TCP und UDP liegen sowohl in der Konfiguration als auch im Verbindungsverhalten. In der Docker Compose-Datei muss das Protokoll im ports-Parameter explizit angegeben werden, z.B. ports: "9000:8080/tcp". TCP erfordert außerdem, bevor Daten gesendet werden können, zunächst einen Verbindungsaufbau. In Java geschieht dies über ServerSocket (serverseitig) und Socket (clientseitig). Bei UDP hingegen ist kein Verbindungsaufbau notwendig. In Java wird dafür DatagramSocket und DatagramPacket verwendet. Der Client sendet Pakete direkt, ohne vorher eine Verbindung zum Server herzustellen.

> 2. die Eignung von reinen TCP und UDP für verschiedene Anwendungsfälle in verteilten Systemen.
 2. TCP eignet sich überall dort, wo Datenvollständigkeit wichtiger ist als Geschwindigkeit. In verteilten Systemen bedeutet das: Microservice-Kommunikation via REST, Datenbankzugriffe, und alle Systeme, bei denen ein verlorenes Paket zu einem inkonsistenten Zustand führen würde (z.B. Banktransaktionen, Bestellvorgänge). UDP eignet sich dort, wo ein veraltetes oder verlorenes Paket schlimmer wäre als gar keins (typisch bei Echtzeit-Anwendungen).

> 3. wie sich ein Serialisierungsformat (z.B. JSON, Protobuf) auf die Kommunikation zwischen Containern in dieser Aufgabe auswirken wurde.
 3. Das Serialisierungsformat beeinflusst die Effizienz der Kommunikation zwischen Containern. JSON überträgt Daten als lesbaren Text und verursacht dadurch einen höheren Overhead. Protobuf hingegen verwendet ein binäres Format, das weniger Bytes benötigt und somit die Netzwerklast reduziert sowie die Übertragung beschleunigt. Beide Container müssen dasselbe Format verwenden, damit die Daten korrekt interpretiert werden können. Der eigentliche Transport der Pakete erfolgt dabei weiterhin über TCP oder UDP. Das Serialisierungsformat beeinflusst nur den Inhalt, nicht den Transportweg.