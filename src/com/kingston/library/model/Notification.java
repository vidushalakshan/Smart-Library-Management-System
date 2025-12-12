package com.kingston.library.model;

import java.util.Date;

public class Notification {
    private String id;
    private String userId;
    private String type;
    private String message;
    private Date timestamp;

    public Notification(String id, String userId, String type, String message) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.message = message;
        this.timestamp = new Date();
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getType() { return type; }
    public String getMessage() { return message; }
    public Date getTimestamp() { return timestamp; }
}
