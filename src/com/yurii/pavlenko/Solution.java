package com.yurii.pavlenko;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * ISS API monitoring utility.
 * Description: Verifies the connectivity to the International Space Station API by checking the HTTP status code.
 */
public class Solution {

    public static void main(String[] args) {
        // API endpoint for ISS real-time location
        String issApiUrl = "http://api.open-notify.org/iss-now.json";

        checkServiceStatus(issApiUrl);
    }

    /**
     * Sends a GET request and displays only the numerical HTTP status code.
     * @param urlSpec the target API URL string
     */
    public static void checkServiceStatus(String urlSpec) {
        // Create the modern HTTP client
        HttpClient client = HttpClient.newHttpClient();

        try {
            // Create URI from the URL string
            URI uri = URI.create(urlSpec);

            // Prepare the HTTP GET request
            HttpRequest request = HttpRequest.newBuilder().uri(uri).GET().build();

            // Send request and discard the response body to save resources
            // We use Void as the generic type because we don't need the body data
            HttpResponse<Void> response = client.send(request, HttpResponse.BodyHandlers.discarding());

            // Extract the numerical HTTP status code
            int statusCode = response.statusCode();

            // Output the result to the console
            System.out.println("ISS API Status Code: " + statusCode);

        } catch (IllegalArgumentException e) {
            // Handles potential URL syntax issues
            System.out.println("Error: Invalid URI format.");
        } catch (IOException e) {
            // Handles connection problems or timeouts
            System.out.println("Network Error: Unable to reach the ISS API service.");
        } catch (InterruptedException e) {
            // Restore the interrupted thread status
            Thread.currentThread().interrupt();
            System.out.println("The monitoring process was interrupted.");
        } catch (Exception e) {
            // General safety net for unexpected issues
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}