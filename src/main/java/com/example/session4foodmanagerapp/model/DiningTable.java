package com.example.session4foodmanagerapp.model;

public class DiningTable {
    private Integer id;
    private String name;
    private Integer capacity;
    private boolean occupied;

    public DiningTable(Integer id, String name, Integer capacity, boolean occupied) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.occupied = occupied;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public boolean isOccupied() { return occupied; }
    public void setOccupied(boolean occupied) { this.occupied = occupied; }
}