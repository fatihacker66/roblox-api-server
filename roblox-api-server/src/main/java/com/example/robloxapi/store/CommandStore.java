package com.example.robloxapi.store;

import com.example.robloxapi.model.Command;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class CommandStore {

    private final Map<String, Command> commands = new ConcurrentHashMap<>();

    public void put(String jobId, Command cmd) {
        commands.put(jobId, cmd);
    }

    public Command poll(String jobId) {
        return commands.remove(jobId);
    }
}