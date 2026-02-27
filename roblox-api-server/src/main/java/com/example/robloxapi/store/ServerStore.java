package com.example.robloxapi.store;

import com.example.robloxapi.model.RobloxReport;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ServerStore {

    private final Map<String, RobloxReport> servers = new ConcurrentHashMap<>();

    public void put(String jobId, RobloxReport report) {
        servers.put(jobId, report);
    }

    public Map<String, RobloxReport> getAll() {
        return servers;
    }
}