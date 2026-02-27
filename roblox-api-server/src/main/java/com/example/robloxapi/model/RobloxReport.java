package com.example.robloxapi.model;

import java.util.List;

public class RobloxReport {

    private String key;
    private String gameName;
    private long placeId;
    private String jobId;
    private List<PlayerInfo> players;

    public static class PlayerInfo {
        public String name;
        public long userId;
    }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    public String getGameName() { return gameName; }
    public void setGameName(String gameName) { this.gameName = gameName; }

    public long getPlaceId() { return placeId; }
    public void setPlaceId(long placeId) { this.placeId = placeId; }

    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }

    public List<PlayerInfo> getPlayers() { return players; }
    public void setPlayers(List<PlayerInfo> players) { this.players = players; }
}