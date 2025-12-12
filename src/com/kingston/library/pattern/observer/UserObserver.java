package com.kingston.library.pattern.observer;

import com.kingston.library.model.Notification;
import java.util.*;
public class UserObserver implements Observer {
    private String userId;
    private List<Notification> notifications = new ArrayList<>();

    public UserObserver(String userId) {
        this.userId = userId;
    }

    @Override
    public void update(Notification notification) {
        if (notification.getUserId().equals(userId)) {
            notifications.add(notification);
        }
    }

    public List<Notification> getNotifications() {
        return notifications;
    }
}