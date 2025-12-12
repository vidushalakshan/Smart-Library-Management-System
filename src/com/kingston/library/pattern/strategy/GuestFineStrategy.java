package com.kingston.library.pattern.strategy;
public class GuestFineStrategy implements FineStrategy {
    @Override
    public double calculateFine(int daysOverdue) {
        return daysOverdue * 100.0;
    }
}