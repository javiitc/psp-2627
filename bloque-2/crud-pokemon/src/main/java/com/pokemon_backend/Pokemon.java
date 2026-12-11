package com.pokemon_backend;

public class Pokemon {
    private int id;
    private String name;
    private String type;
    private int experience;
    private int weight;
    private int sortOrder;

    public Pokemon(int id, String name, String type, int experience, int weight, int sortOrder) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.experience = experience;
        this.weight = weight;
        this.sortOrder = sortOrder;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getExperience() {
        return experience;
    }

    public int getWeight() {
        return weight;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    @Override
    public String toString() {
        return "[" + id + ", " + name + ", " + type + ", " + weight + "]";
    }
}
