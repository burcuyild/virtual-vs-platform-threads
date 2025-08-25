package com.burcuyildirim.virtualthreads;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class LoadTest {

    public static void main(String[] args) {
        String[] endpoints = {
                "http://localhost:8080/platform",
                "http://localhost:8080/virtual"
        };

        int[] requestCounts = {50, 100, 500};

        for (int totalRequests : requestCounts) {
            for (String endpoint : endpoints) {
                System.out.println("Testing: " + endpoint + " with " + totalRequests + " requests");

                try {
                    URL url = new URL(endpoint + "?totalRequests=" + totalRequests);
                    HttpURLConnection con = (HttpURLConnection) url.openConnection();
                    con.setRequestMethod("GET");

                    BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
                    String inputLine;
                    while ((inputLine = in.readLine()) != null) {
                        System.out.println(inputLine);
                    }
                    in.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }

                System.out.println();
            }
        }
    }
}
