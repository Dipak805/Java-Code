package com.demo.model;

public class IPLTeam {

    private int id;
    private String name;
    private String captain;
    private int trophies;

    public IPLTeam() {}

    public IPLTeam(int id, String name, String captain, int trophies) {
        this.id = id;
        this.name = name;
        this.captain = captain;
        this.trophies = trophies;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCaptain() { return captain; }
    public void setCaptain(String captain) { this.captain = captain; }

    public int getTrophies() { return trophies; }
    public void setTrophies(int trophies) { this.trophies = trophies; }
}
