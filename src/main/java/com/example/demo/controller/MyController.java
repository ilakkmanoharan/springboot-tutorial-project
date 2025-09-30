// Package declaration – defines the namespace (like a folder structure).
// This class belongs to `com.example.demo.controller`.
package com.example.demo.controller;

// Importing our custom model class `MyClient` (you will define it in `model/` package).
import com.example.demo.model.MyClient;

// Importing Spring Web annotations and utilities that let us create REST APIs.
// These include @RestController, @RequestMapping, @PostMapping, @GetMapping, etc.
import org.springframework.web.bind.annotation.*;

// Importing Java's built-in collection framework classes for storing clients.
import java.util.ArrayList;
import java.util.List;

// @RestController tells Spring Boot that this class will handle REST API requests.
// It automatically applies @ResponseBody to all methods, meaning the returned data
// is written directly to the HTTP response (e.g., JSON).
@RestController

// @RequestMapping("/clients") sets the *base URL path* for all APIs in this controller.
// Example: if you define @GetMapping("/all"), the full URL becomes "/clients/all".
@RequestMapping("/clients")
public class MyController {

    // A simple in-memory "database" using Java's ArrayList.
    // This stores all client objects during runtime.
    // NOTE: Since this is not persistent, data will be lost when the app restarts.
    private final List<MyClient> clients = new ArrayList<>();

    // @PostMapping("/add") means this method will handle HTTP POST requests
    // to the endpoint: /clients/add.
    //
    // Example request (JSON body):
    // {
    //   "id": 1,
    //   "name": "Alice"
    // }
    //
    // @RequestBody tells Spring to automatically take the incoming JSON request,
    // deserialize it into a MyClient object, and pass it as the parameter.
    @PostMapping("/add")
    public String addClient(@RequestBody MyClient client) {
        // Add the received client object to the in-memory list.
        clients.add(client);

        // Return a simple success message. Spring automatically wraps this into JSON/plain text.
        return "success";
    }

    // @GetMapping("/all") means this method will handle HTTP GET requests
    // to the endpoint: /clients/all.
    //
    // Example request: GET http://localhost:8080/clients/all
    //
    // Spring will automatically convert the returned List<MyClient>
    // into a JSON array in the HTTP response.
    @GetMapping("/all")
    public List<MyClient> getAllClients() {
        // Return the entire list of clients as JSON.
        return clients;
    }
}



//💡 How it works in practice
//POST /clients/add → Adds a new client from JSON body.
//GET /clients/all → Returns all clients as a JSON array.
//This is a super minimal in-memory REST API. In a real-world project, you’d likely use:
//A Service layer for business logic.
//A Repository (like Spring Data JPA) for persistence with a database.
