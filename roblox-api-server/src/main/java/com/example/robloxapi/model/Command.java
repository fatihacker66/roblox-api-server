package com.example.robloxapi.model;

public class Command {

    private String type;      
    private String player;      
    private Integer duration;

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getPlayer() { return player; }
    public void setPlayer(String player) { this.player = player; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
}