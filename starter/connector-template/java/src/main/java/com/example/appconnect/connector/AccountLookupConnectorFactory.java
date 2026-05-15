package com.example.appconnect.connector;

public class AccountLookupConnectorFactory {

    public String connectorId() {
        return "account-lookup-starter";
    }

    public LookupAccountOperation lookupAccountOperation() {
        return new LookupAccountOperation();
    }
}
