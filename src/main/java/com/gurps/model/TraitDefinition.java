package com.gurps.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class TraitDefinition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int cost;
    private int maxLevel;

    @OneToMany(mappedBy = "definition", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Trait> traits = new ArrayList<>();

    private String description;

    @Enumerated(EnumType.STRING)
    private TraitType type;

    public TraitDefinition() { }
    public TraitDefinition(String name, int cost, int maxLevel, String description, TraitType type) {
        this.name = name;
        this.cost = cost;
        this.maxLevel = maxLevel;
        this.description = description;
        this.type = type;
    }

    public Long getId() { return id; }
//    public void setId(Long id) {this.id = id; }

    public String getName() { return name; }
//    public void setName(String name) { this.name = name; }

    public int getCost() { return cost; }
//    public void setCost(int cost) { this.cost = cost; }

    public int getMaxLevel() { return maxLevel; }
//    public void setMaxLevel(int maxLevel) { this.maxLevel = maxLevel; }

    public String getDescription() { return description; }
//    public void setDescription(String description) { this.description = description; }

    public TraitType getType() { return type; }
//    public void setType(TraitType type) {this.type = type; }
}
