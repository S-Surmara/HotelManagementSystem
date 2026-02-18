package org.example.Entity;

import java.util.UUID;

public class Guest {
    String id;
    String name;
    String govtId;

    public Guest(String name,String govtId){
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.govtId = govtId;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGovtId() {
        return govtId;
    }
}
