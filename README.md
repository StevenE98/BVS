# BvS-a1



## Getting started

To make it easy for you to get started with GitLab, here's a list of recommended next steps.

Already a pro? Just edit this README.md and make it your own. Want to make it easy? [Use the template at the bottom](#editing-this-readme)!

## Add your files

* [Create](https://docs.gitlab.com/user/project/repository/web_editor/#create-a-file) or [upload](https://docs.gitlab.com/user/project/repository/web_editor/#upload-a-file) files
* [Add files using the command line](https://docs.gitlab.com/topics/git/add_files/#add-files-to-a-git-repository) or push an existing Git repository with the following command:

```
cd existing_repo
git remote add origin https://gitlab.fa1.hs-furtwangen.de/ari41732/bvs-a1.git
git branch -M main
git push -uf origin main
```

## Integrate with your tools

* [Set up project integrations](https://gitlab.fa1.hs-furtwangen.de/ari41732/bvs-a1/-/settings/integrations)

## Collaborate with your team

* [Invite team members and collaborators](https://docs.gitlab.com/user/project/members/)
* [Create a new merge request](https://docs.gitlab.com/user/project/merge_requests/creating_merge_requests/)
* [Automatically close issues from merge requests](https://docs.gitlab.com/user/project/issues/managing_issues/#closing-issues-automatically)
* [Enable merge request approvals](https://docs.gitlab.com/user/project/merge_requests/approvals/)
* [Set auto-merge](https://docs.gitlab.com/user/project/merge_requests/auto_merge/)

## Test and Deploy

Use the built-in continuous integration in GitLab.

* [Get started with GitLab CI/CD](https://docs.gitlab.com/ci/quick_start/)
* [Analyze your code for known vulnerabilities with Static Application Security Testing (SAST)](https://docs.gitlab.com/user/application_security/sast/)
* [Deploy to Kubernetes, Amazon EC2, or Amazon ECS using Auto Deploy](https://docs.gitlab.com/topics/autodevops/requirements/)
* [Use pull-based deployments for improved Kubernetes management](https://docs.gitlab.com/user/clusters/agent/)
* [Set up protected environments](https://docs.gitlab.com/ci/environments/protected_environments/)

***

# Editing this README

When you're ready to make this README your own, just edit this file and use the handy template below (or feel free to structure it however you want - this is just a starting point!). Thanks to [makeareadme.com](https://www.makeareadme.com/) for this template.

## Suggestions for a good README

Every project is different, so consider which of these sections apply to yours. The sections used in the template are suggestions for most open source projects. Also keep in mind that while a README can be too long and detailed, too long is better than too short. If you think your README is too long, consider utilizing another form of documentation rather than cutting out information.

## Name
Aufgabe 01: Aufwärmübung Virtualisierung & Kommunikation

Q1: Schreiben Sie ein Programm (myapp) in Sprachen Ihrer Wahl, das einen
UDP Socket aufmacht und auf Daten lauscht. Dieses Programm soll eine bestimmte ma-
thematische Funktion implementieren und die auf jede empfangene Byte durchf ̈uhren


Q2: In diesem Schritt werden Sie einen Docker-Container erstellen, der das
Programm myapp ausf ̈uhrt. Erstellen Sie ein Dockerfile, das die notwendigen Schritte
zum Erstellen des Containers beschreibt. Stellen Sie sicher, dass der Container die
Konfigurationsparameter als Umgebungsvariablen akzeptiert.
Bauen Sie das Docker-Image mit dem Namen myapp image. Erstellen Sie ein Docker
Compose-File, der drei Containers (Namen C1, C2 und C3) aus dem Image startet.
Alle Containers sollen auf dem Port 8080 lauschen. Container C1 soll die Addition
durchf ̈uhren, C2 die Verdopplung und C3 die Subtraktion. Container C1 soll die Er-
gebnisse an C2 weiterleiten, C2 an C3 und C3 an den Host zur ̈uckgeben

A2: 
container myapp_image:
![container myapp_image](image-3.png)


Q3:  Container C1 und C3 sollen jeweils sich ein Port mit dem Host teilen, damit
der Host mit den Containern kommunizieren kann. Der Host teilt sich port 9000 mit
C1 und 9001 mit C3. Container C2 soll nur mit C1 und C3 kommunizieren.  ̈Uber die
geteilten Ports soll der Host mit C1 und C3 mit dem Host kommunizieren k ̈onnen.
Passen Sie das Docker Compose-File entsprechend an.
Schicken Sie nun Daten an C1 und  ̈uberpr ̈ufen Sie, ob die Ergebnisse korrekt sind.
Verwenden Sie nc um UDP-Pakete an C1 zu senden und die Ergebnisse von C3 zu
empfangen.

A3:

ncat -u localhost 9000:
![ncat -u localhost 9000](image-4.png)

Q4:  Ersetzen Sie die UDP-Sockets durch TCP-Sockets in Ihrem Programm. ̈Uberpr ̈ufen Sie, ob die Kommunikation zwischen den Containern und dem Host weiter-
hin funktioniert. Erstellen Sie ein neues Docker-Image mit dem Namen myapp tcp image
und verwenden Sie es in Ihrem Docker Compose-File.

myapp_tcp_image:
![myapp_tcp_image](image.png)

container Übersicht:
![container status](image-2.png)

ncat localhost 9000:
![ncat localhost 9000](image-1.png)


Q5:Beschreiben Sie kurz
•die Unterschiede zwischen der Verwendung von TCP und UDP in Ihrem Pro-
gramm in Bezug auf die Containerkommunikation und Start-up Verhalten.

• Die Unterschiede zwischen TCP und UDP liegen sowohl in der Konfiguration als auch im Verbindungsverhalten. In der Docker Compose-Datei muss das Protokoll im ports-Parameter explizit angegeben werden, z.B. ports: "9000:8080/tcp". TCP erfordert außerdem, bevor Daten gesendet werden können, zunächst einen Verbindungsaufbau. In Java geschieht dies über ServerSocket (serverseitig) und Socket (clientseitig).
Bei UDP hingegen ist kein Verbindungsaufbau notwendig. In Java wird dafür DatagramSocket und DatagramPacket verwendet. Der Client sendet Pakete direkt, ohne vorher eine Verbindung zum Server herzustellen.



•die Eignung von reinen TCP und UDP fur verschiedene Anwendungsf ̈alle in verteilten Systemen. 

TCP eignet sich überall dort, wo Datenvollständigkeit wichtiger ist als Geschwindigkeit. In verteilten Systemen bedeutet das: Microservice-Kommunikation via REST, Datenbankzugriffe, und alle Systeme, bei denen ein verlorenes Paket zu einem inkonsistenten Zustand führen würde (z.B. Banktransaktionen, Bestellvorgänge).
UDP eignet sich dort, wo ein veraltetes oder verlorenes Paket schlimmer wäre als gar keins (typisch bei Echtzeit-Anwendungen).


•wie sich ein Serialisierungsformat (z.B. JSON, Protobuf) auf die Kommunikation
zwischen Containern in dieser Aufgabe auswirken wurde



## Description
Let people know what your project can do specifically. Provide context and add a link to any reference visitors might be unfamiliar with. A list of Features or a Background subsection can also be added here. If there are alternatives to your project, this is a good place to list differentiating factors.

## Badges
On some READMEs, you may see small images that convey metadata, such as whether or not all the tests are passing for the project. You can use Shields to add some to your README. Many services also have instructions for adding a badge.

## Visuals
Depending on what you are making, it can be a good idea to include screenshots or even a video (you'll frequently see GIFs rather than actual videos). Tools like ttygif can help, but check out Asciinema for a more sophisticated method.

## Installation
Within a particular ecosystem, there may be a common way of installing things, such as using Yarn, NuGet, or Homebrew. However, consider the possibility that whoever is reading your README is a novice and would like more guidance. Listing specific steps helps remove ambiguity and gets people to using your project as quickly as possible. If it only runs in a specific context like a particular programming language version or operating system or has dependencies that have to be installed manually, also add a Requirements subsection.

## Usage
Use examples liberally, and show the expected output if you can. It's helpful to have inline the smallest example of usage that you can demonstrate, while providing links to more sophisticated examples if they are too long to reasonably include in the README.

## Support
Tell people where they can go to for help. It can be any combination of an issue tracker, a chat room, an email address, etc.

## Roadmap
If you have ideas for releases in the future, it is a good idea to list them in the README.

## Contributing
State if you are open to contributions and what your requirements are for accepting them.

For people who want to make changes to your project, it's helpful to have some documentation on how to get started. Perhaps there is a script that they should run or some environment variables that they need to set. Make these steps explicit. These instructions could also be useful to your future self.

You can also document commands to lint the code or run tests. These steps help to ensure high code quality and reduce the likelihood that the changes inadvertently break something. Having instructions for running tests is especially helpful if it requires external setup, such as starting a Selenium server for testing in a browser.

## Authors and acknowledgment
Show your appreciation to those who have contributed to the project.

## License
For open source projects, say how it is licensed.

## Project status
If you have run out of energy or time for your project, put a note at the top of the README saying that development has slowed down or stopped completely. Someone may choose to fork your project or volunteer to step in as a maintainer or owner, allowing your project to keep going. You can also make an explicit request for maintainers.
