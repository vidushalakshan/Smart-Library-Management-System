package com.kingston.library.pattern.strategy;
public class FacultyFineStrategy implements FineStrategy {
    @Override
    public double calculateFine(int daysOverdue) {
        return daysOverdue * 20.0;
    }
}