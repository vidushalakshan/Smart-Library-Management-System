package com.kingston.library.model;

import java.util.Date;

public class Reservation {
    private String userId;
    private Date reservationDate;

    public Reservation(String userId) {
        this.userId = userId;
        this.reservationDate = new Date();
    }

    public String getUserId() { return userId; }
    public Date getReservationDate() { return reservationDate; }
}