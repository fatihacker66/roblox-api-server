package com.example.robloxapi.controller;

import com.example.robloxapi.model.RobloxReport;
import com.example.robloxapi.model.Command;
import com.example.robloxapi.store.ServerStore;
import com.example.robloxapi.store.CommandStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/roblox")
public class RobloxController {

    private final ServerStore store;
    private final CommandStore commandStore;

    // Panel ile önceden paylaşılan Secret
    private static final String SECRET = "roblox-secret-123";

    public RobloxController(ServerStore store, CommandStore commandStore) {
        this.store = store;
        this.commandStore = commandStore;
    }

    // Roblox durum raporu gönderir
    @PostMapping("/report")
    public ResponseEntity<Void> report(@RequestBody RobloxReport report) {
        if (!SECRET.equals(report.getKey())) return ResponseEntity.status(401).build();
        if (report.getJobId() == null || report.getJobId().isEmpty()) return ResponseEntity.badRequest().build();
        store.put(report.getJobId(), report);
        return ResponseEntity.ok().build();
    }

    // Panel / debug için tüm serverlar
    @GetMapping("/servers")
    public Map<String, RobloxReport> servers() {
        return store.getAll();
    }

    // Roblox server komut çeker
    @GetMapping("/command")
    public Command getCommand(@RequestParam String jobId) {
        return commandStore.poll(jobId);  // çekildiğinde silinir
    }

    // Panelden gelen komutları kaydet (Secret kontrolü var)
    @PostMapping("/command/{jobId}")
    public ResponseEntity<Void> sendCommand(@PathVariable String jobId, @RequestBody Command command) {
        if (!SECRET.equals(command.getSecret())) {
            return ResponseEntity.status(401).build(); // Secret yanlışsa kabul etme
        }
        commandStore.put(jobId, command);
        return ResponseEntity.ok().build();
    }
}