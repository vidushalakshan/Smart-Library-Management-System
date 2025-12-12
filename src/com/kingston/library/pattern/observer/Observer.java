package com.kingston.library.pattern.observer;

import com.kingston.library.model.Notification;
public interface Observer {
    void update(Notification notification);
}