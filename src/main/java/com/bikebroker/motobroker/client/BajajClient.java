package com.bikebroker.motobroker.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class BajajClient {

    private final RestClient bajajRestClient;

    public String fetchSparePart(String partCode) {
        return "Fetched Part from Bajaj API -> Code: " + partCode + " [Status: AVAILABLE, Base Price: $100.0]";
    }
}