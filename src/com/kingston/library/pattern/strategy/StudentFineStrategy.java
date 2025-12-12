package com.kingston.library.pattern.strategy;
public class StudentFineStrategy implements FineStrategy {
    @Override
    public double calculateFine(int daysOverdue) {
        return daysOverdue * 50.0;
    }
}