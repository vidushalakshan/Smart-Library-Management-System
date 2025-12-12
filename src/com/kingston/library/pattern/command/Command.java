package com.kingston.library.pattern.command;

public interface Command {
    boolean execute();
    String getLog();
}