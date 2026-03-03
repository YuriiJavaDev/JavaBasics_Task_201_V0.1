# ISS API Health Checker (JavaBasics_Task_201_V0.1)

## 📖 Description
In space monitoring systems, verifying API availability is a critical task. This project implements a lightweight "ping" logic to check the International Space Station (ISS) location service. By using an optimized response handler, we extract only the HTTP status code without consuming bandwidth for the response body.

## 📋 Requirements Compliance
- **HttpClient**: Initialize a high-level Java 11 client.
- **GET Request**: Target the ISS current location API endpoint.
- **Optimization**: Use `HttpResponse.BodyHandlers.ofString()` or `discarding()` to minimize overhead.
- **Status Extraction**: Retrieve and display the raw integer status code (e.g., 200).
- **Error Handling**: Implement `try-catch` blocks to handle connection timeouts and URI errors.

## 🚀 Architectural Stack
- Java 11+ (Standard HTTP Client API)

## 🏗️ Implementation Details
The application sends a request to the ISS API. Since we only care about the connection health, we use `BodyHandlers.discarding()`. This tells the HTTP client to ignore the incoming data stream after reading the headers, making the check extremely fast and memory-efficient.

## 📋 Expected result
```text
ISS API Status Code: 200
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Solution {

    public static void main(String[] args) {
        String issApiUrl = "http://api.open-notify.org/iss-now.json";
        checkServiceStatus(issApiUrl);
    }

    public static void checkServiceStatus(String urlSpec) {
        HttpClient client = HttpClient.newHttpClient();

        try {
            URI uri = URI.create(urlSpec);
            HttpRequest request = HttpRequest.newBuilder().uri(uri).GET().build();
            HttpResponse<Void> response = client.send(request, HttpResponse.BodyHandlers.discarding());
            int statusCode = response.statusCode();
            System.out.println("ISS API Status Code: " + statusCode);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid URI format.");
        } catch (IOException e) {
            System.out.println("Network Error: Unable to reach the ISS API service.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("The monitoring process was interrupted.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
