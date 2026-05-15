package com.example.appconnect.connector;

import java.util.Map;

public class LookupAccountOperation {

    public Map<String, Object> execute(String accountId) {
        return Map.of(
            "accountId", accountId,
            "status", "starter-response",
            "message", "Replace this payload mapping with a real target-system response."
        );
    }
}
