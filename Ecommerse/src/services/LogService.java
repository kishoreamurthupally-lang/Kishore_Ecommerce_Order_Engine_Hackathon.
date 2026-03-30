package services;

import java.util.*;

public class LogService {

    private List<String> logs = new ArrayList<>();

    public void addLog(String log) {
        logs.add(log);
    }

    public void showLogs() {

        if (logs.isEmpty()) {
            System.out.println("No logs");
            return;
        }

        for (String l : logs) {
            System.out.println(l);
        }
    }
}