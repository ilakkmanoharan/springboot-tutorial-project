// The "package" statement defines the namespace for this class.
// Think of it like a folder structure for organizing your code.
// Here, the package is `com.example.demo`, which means the class
// belongs to that logical grouping.
package com.example.demo;

// Import statements bring in classes from external libraries or frameworks
// so we can use them in this file.

// `SpringApplication` is a helper class that bootstraps the Spring Boot application.
// It sets up the application context, starts the embedded server (like Tomcat),
// and performs all the behind-the-scenes wiring for you.
import org.springframework.boot.SpringApplication;

// `SpringBootApplication` is a special annotation that tells Spring Boot
// this is the *main entry point* of the application.
// It combines three useful annotations:
// 1. @Configuration – Marks the class as a source of bean definitions.
// 2. @EnableAutoConfiguration – Enables Spring Boot's auto-configuration magic,
//    which automatically configures components based on your project setup.
// 3. @ComponentScan – Automatically scans the current package and sub-packages
//    for Spring-managed components (like controllers, services, etc.).
import org.springframework.boot.autoconfigure.SpringBootApplication;

// This annotation marks this class as the starting point of the Spring Boot app.
@SpringBootApplication
public class DemoApplication {

    // This is the `main` method – the standard entry point for any Java application.
    // When you run the program, execution starts here.
    public static void main(String[] args) {
        // `SpringApplication.run(...)` starts the Spring Boot application.
        // What it does:
        // - Creates the ApplicationContext (Spring's container for beans).
        // - Performs classpath scans to detect components.
        // - Starts the embedded web server (e.g., Tomcat) if it's a web app.
        // - Keeps the application running until explicitly stopped.
        SpringApplication.run(DemoApplication.class, args);
    }
}
