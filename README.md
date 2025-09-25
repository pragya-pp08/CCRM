Campus Course & Records Manager (CCRM)

## Project Overview

This is a console based java project for managing students, courses, enrollments, and grades in an educational institution. This project includes object-oriented programming and also polymorphism,encapsulation and abstraction.

## Features

-**Student Management and Course Management**: Add, list, update, and deactivate students and courses.
- **Enrollment System and Grading System**: Enroll students in courses,record grades,calculate gpa.
- **Reporting**: Generate various reports using the Java Streams API.
- **File Operations**: Basic import/export functionality.

## Technical Implementation

- **Object-Oriented Programming**: Encapsulation, inheritance, polymorphism, abstraction.
- **Design Patterns**: Singleton (`AppConfig`), Builder (`Course.Builder`).
- **Java Features**: Streams API, enums, exception handling, collections.
- **Architecture**: Layered architecture with domain, service, and presentation layers.

## Project Structure

```
CCRM/
├── src/
│   ├── main/java/
│   │   ├── domain/           # Entity classes (Student, Course, etc.)
│   │   ├── service/          # Business logic
│   │   ├── util/             # Utilities and exceptions
│   │   └── CCRMApp.java      # Main application class
│   └── test/java/          # Unit tests (if any)
├── data/                   # Sample data files
├── docs/                   # Documentation
└── README.md
```

-----

## Installation & Setup Guide ⚙️

### A. Java JDK Installation on Windows

This guide uses **JDK 17**, the current Long-Term Support (LTS) version.

1.  **Download the JDK:** Go to the official [Oracle JDK download page](https://www.oracle.com/java/technologies/downloads/) and download the Windows installer for JDK 17.

2.  **Run the Installer:** Double-click the downloaded `.exe` file and follow the on-screen instructions. You can use the default installation path.

3.  **Configure Environment Variables:** This step is crucial for running Java from anywhere on your system.

    * Search for "Environment Variables" in the Windows Start menu and open the dialog box.
    * Click "Environment Variables..."
    * Under "System variables," click "New..." and create a new variable named `JAVA_HOME` with the value set to your JDK installation path (e.g., `C:\Program Files\Java\jdk-17`).
    * Next, find the `Path` variable under "System variables," select it, and click "Edit...".
    * Click "New" and add `%JAVA_HOME%\bin` to the list.
    * Click "OK" to close all dialogs.

4.  **Verify Installation:** Open a new command prompt and run the following command. The output should show the JDK version you installed.

    *Replace this with your own screenshot.*

### B. Project Setup in IntelliJ IDEA
This project is configured to run smoothly in IntelliJ IDEA.

Create a New Project:

Open IntelliJ IDEA and select File > New > Project....

In the New Project window, choose Java. Ensure the correct SDK is selected (e.g., a version of JDK 17 or higher).

Click Next and then Next again to proceed without a template.

Enter "CCRM" as the project name and choose a location on your machine.

Click Finish.

Import Project Code:

In your file explorer, navigate to the src, data, and docs folders from your project directory.

Drag and drop these folders directly into the CCRM project root in the IntelliJ IDEA Project view on the left-hand side.

A dialog box will appear. Confirm that you want to add the files and click OK.

Run the Application:

In the Project view, navigate to CCRM/src/main/java/edu/ccrm/cli/CCRMApp.java.

Right-click on the CCRMApp.java file.

Select Run 'CCRMApp.main()'.

IntelliJ IDEA will build and run the application, and the output will be displayed in the Run tool window at the bottom of the screen.


## Java Platform Information & Architecture 💡

### Java Evolution Timeline

* **1996:** **Java 1.0** is released with the "Write Once, Run Anywhere" principle.
* **2004:** **Java 5.0 (Tiger)** introduces major features like Generics, Enums, and Annotations, significantly modernizing the language.
* **2014:** **Java 8** is released, bringing **Lambda Expressions** and the **Streams API** to facilitate functional-style programming.
* **2017:** **Java 9** introduces the Java Platform Module System (JPMS), also known as Project Jigsaw.
* **2021:** **Java 17**, the current Long-Term Support (LTS) release, is widely adopted in production environments.

### Differentiating Java Platforms

| Platform | Purpose & Scope | Common Use Cases |
| :--- | :--- | :--- |
| **Java SE** <br> (Standard Edition) | The **core** platform for general-purpose computing. It provides all the fundamental libraries and APIs for building desktop, console, and applet-based applications. | Desktop applications, command-line tools, and foundational libraries. |
| **Java EE** <br> (Enterprise Edition) | An **extension** of Java SE with additional APIs for building large-scale, distributed, multi-tiered server-side applications. It includes technologies for web services, databases, and enterprise-level business logic. | Web applications, enterprise systems, and microservices. |
| **Java ME** <br> (Micro Edition) | A **subset** of Java SE designed for devices with limited resources, such as mobile phones and embedded systems. It includes a smaller virtual machine and a restricted set of APIs. | Early mobile phones (like J2ME games), set-top boxes, and embedded systems. |

### JDK, JRE, and JVM Explained

The Java architecture consists of three core components that work together to compile and run Java programs.

* **JVM (Java Virtual Machine):** The foundational component. The JVM is an abstract machine that provides a runtime environment to execute Java bytecode. It's the key to Java's platform independence, as the JVM translates the bytecode (`.class` files) into the native machine code of the underlying operating system.
* **JRE (Java Runtime Environment):** A collection of tools and libraries that you need to run a Java program. It includes the **JVM** and the core class libraries (e.g., `java.util`, `java.io`). If you only want to run Java applications, the JRE is all you need.
* **JDK (Java Development Kit):** The complete software development kit for Java. It contains the **JRE** and a suite of development tools, including the **compiler (`javac`)**, a debugger, and other utilities. The JDK is required for creating and compiling new Java applications.

-----

## How to Use

### Basic Workflow

1.  **Add Students:** Menu Option 1 → Add Student
2.  **Add Courses:** Menu Option 2 → Add Course (uses Builder pattern)
3.  **Enroll Students:** Menu Option 3 → Enroll Student in Course
4.  **Assign Grades:** Menu Option 3 → Assign Grade to Student
5.  **Generate Reports:** Menu Option 6 → Various reports

### Sample Test Data

**Students:**

- ID: S001, Registration: 2023001, Name: John Smith, Email: john@uni.edu
- ID: S002, Registration: 2023002, Name: Emma Johnson, Email: emma@uni.edu

**Courses:**

- Code: CS101, Title: Programming, Credits: 3, Instructor: Dr. Wilson, Semester: SPRING
- Code: MATH201, Title: Calculus, Credits: 4, Instructor: Dr. Lee, Semester: FALL

-----

## Java Concepts Demonstrated

### Core Java Features

- Variables, operators, control structures
- Arrays, collections, and strings
- Exception handling with custom exceptions

### Object-Oriented Programming

- Four pillars: Encapsulation, Inheritance, Polymorphism, Abstraction
- Abstract classes and method overriding
- Package organization and access modifiers

### Advanced Concepts

- Enums with properties (Semester, Grade)
- Singleton pattern (AppConfig)
- Builder pattern (Course.Builder)
- Streams API for data processing
- Date/Time API for timestamps

-----

## Acknowledgments

This project fulfills the requirements for the Programming in Java course project, demonstrating a comprehensive understanding of Java SE development.
