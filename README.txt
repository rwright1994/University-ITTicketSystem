The University Ticketeer

Java Version: JDK 21
Build System: Gradle (Kotlin DSL)
Database: MongoDB
Github: https://github.com/rwright1994/University-ITTicketSystem
Video URL: https://www.youtube.com/watch?v=Npx3Feczj2k
Project Description

The University Ticketeer is a Java-based, console application designed to provide a centralized IT support ticketing system for university students, employees, and IT support technicians.
Users can submit and manage IT support tickets, communicate through ticket notes, and monitor ticket statuses. The application also provides IT support technicians with ticket management 
functionality and service metrics to meet business needs.

Build and Dependency Instructions

The application uses Gradle as its build system and Maven Central as its dependency repository.
The following dependencies are used:
- MongoDB Java Sync Driver: org.mongodb:mongodb-driver-sync
- MongoDB Driver BOM: org.mongodb:mongodb-driver-bom:5.13.0
- JUnit Jupiter: Automated unit testing.
- Apache Commons Math: org.apache.commons:commons-math3:3.6.1
- Guava: com.google.guava:guava

Dependencies are managed through the project's build.gradle.kts file. Included is a pom.xml genereated using Mavens publications library.

Building the Application

First create the 'mongodb.properties' file in /lib and add the connection string information, save it and then proceed to building the application.

1. Clone the Git repository.
2. Open the project in Eclipse or another Java-compatible IDE.
3. Ensure JDK 21 is configured as the project's JDK.
4. Allow Gradle to synchronize and download the required dependencies.

Alternatively, build the application using the Gradle wrapper:

- ./gradlew build
- ./gradlew run

Or, on Windows:

- .\gradlew.bat build

Running the Application
1. Clone or download the project from the Git repository.
2. Open the project in Eclipse or another compatible Java IDE.
3. Ensure JDK 21 is configured.
4. Configure MongoDB as described above if using persistent database storage using the provided crendtials.
5. Locate Main.java in the project and it to launch the application.

Alternatively, use Gradle to run the application if the project has the appropriate application configuration:


Running Automated Tests

The application includes automated JUnit tests covering the TicketService and MetricsService functionality
The tests use in-memory repositories, allowing the service logic to be tested without requiring a MongoDB connection.

To execute all automated tests, run:

./gradlew test

Alternatively, individual test classes can be executed through Eclipse:
1. Locate MemoryServiceTest.java.
2. Right-click and select Run As → JUnit Test.
3. Repeat the process for MetricServiceTest.java.

Setup and Sample Data

No additional sample data import is required.
Sample users are provided with the application and are available when running the program. Additional users and tickets can also be created through the application.
Please refer to UserDatabase.jpeg for a reference list of the available sample users, including their user IDs and account types.
