package com.yatrax.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
public interface PromotionObserver {
    void onPromotionUpdate(String message);
}
class CascadePromotionLogger implements PromotionObserver {
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss");
    private final List<String> logs = Collections.synchronizedList(new ArrayList<>());
    @Override
    public void onPromotionUpdate(String message) {
        // TODO Auto-generated method stub
         String entry = "[" + LocalDateTime.now().format(TIME_FMT) + "] " + message;
            logs.add(entry);
            System.out.println("\u001B[36m[CASCADE PROMOTION] " + entry + "\u001B[0m");

    }
    public List<String> getLogs() {
        return logs;
    }
    public void clearLogs() {
        logs.clear();
    }
    
}