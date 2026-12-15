PROJECT PROPOSAL
This project creates an application in which users can see or add songs, and they can create comments about those songs or delete one of their comments if they change their opinion.

REQUIREMENTS SPECIFICATION
There is a user interface, so each user can navigate the application and interact with its features, such as logging in or registering , accessing the main page, and navigating to the song or comment sections . The user can enter information, such as their username , which must be registered in the database , or they will not be allowed to enter. They must also have a password of at least eight characters. Additionally , they can add new songs to the database , including the song 's name , singer , album , and duration in seconds, which the application will convert to minutes and seconds in the proper format . They can also add a comment about a song that has been added to the database; if it has not been added, the comment cannot be submitted. The comment only needs the song's name and the comment the user wants to add. Users can also delete a comment they have created by entering the name of the song associated with the comment they wrote .With all this, the application can create or delete data and search for it, for example, to validate that the user attempting to enter the application exists . All this is based on the HTTP POST and GET methods , which are received by the Servlet, which handles them by interacting with the EJB, and this class interacts with the DAO . According to the corresponding request, the Servlet identifies the required action and interacts with the database. If the data is not found or cannot be created, the application will inform the user of the error so they can try again.

SYSTEM ARCHITECTURE
DIAGRAMCLASS DIAGRAM.pdf

DATABASE DESIGN
ENTITY-RELATIONSHIP DIAGRAM.jpg

FRONT-END IMPLEMENTATION
In the folder called Proyect_Lets_Talk

BUSINESS LOGIC IMPLEMENTATION
In the folder called Proyect_Lets_Talk

DATABASE IMPLEMENTATION
In the file called DB_proyect.sql

INTEGRATED APPLICATION
The full folder called Proyect_Lets_Talk

TESTING DOCUMENTATION
For the white -box testing, I verified that each new interaction and method was written correctly .Then, for the black -box testing, I tried different things with each method to check whether it worked as I wanted and whether it was properly connected to each page, whether the UI buttons worked, and whether the interaction with the database was correct . For example, to verify that the buttons worked as they should, each time I created a new one, I tried it in the application to see whether it produced an error or took me to the correct page . Sometimes it produced errors, such as the address not existing , or it took me to a page I did not want, so I changed it.

FINAL PROJECT REPORT
This project uses an MVC model, in which the view, which is the user interface, is separated from the model, which consists of the object classes. These are controlled and communicated through the controller . In this project, the view consists of the .jsp files and their .css files, the model consists of the Song, User, and Comment classes, and the controller consists of all the Servlets, which communicate with the EJB for each part of the application . The EJB communicates with the DAO, which interacts with the database through JDBC for the connection and uses its methods to create, delete , or search for objects in the database .With all this, the project has implemented each component in its respective part. They interact to generate the final application, and everything was tested together to verify that the interaction between the classes was correct and that the application produced the result I wanted.

PROJECT DEMONSTRATION
DEMONSTRATION-VIDEO

There is also a process bar to understand te comunication better, it is called ProcessBar.drawio.png
