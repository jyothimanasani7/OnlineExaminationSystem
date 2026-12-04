# Online Examination System

A beginner-friendly Java web application built with Java Servlet, HTML, and Maven. A student enters a name, answers five multiple-choice questions, and submits the exam to see an automatically calculated score.

## Technologies
- Java 8
- Java Servlet API 4.0.1 (`javax.servlet`)
- HTML
- Apache Maven
- Apache Tomcat 9
- Jenkins

## Project structure

```text
OnlineExaminationSystem
├── pom.xml
├── Jenkinsfile
├── README.md
└── src
    └── main
        ├── java
        │   └── com
        │       └── example
        │           └── ExamServlet.java
        └── webapp
            ├── index.html
            └── WEB-INF
                └── web.xml
```

## Build locally

From the project directory, run:

```bash
mvn clean package
```

The WAR file is created at `target/online-examination-system.war`.

## Run on Tomcat 9

1. Copy `target/online-examination-system.war` into Tomcat 9's `webapps` directory.
2. Start Tomcat.
3. Open `http://localhost:8080/online-examination-system/` in a browser.

## Jenkins

Create a Pipeline job and connect it to the Git repository containing this project. Jenkins reads the `Jenkinsfile`, runs the Maven build and package stages, and archives the WAR file.

**Note:** This is a learning/demo project. It uses a fixed sample question set and calculates the score in the servlet. It does not include a database, student login, admin panel, or persistent exam history. The Jenkinsfile uses the `sh` step, which is suitable for a Linux Jenkins agent.
