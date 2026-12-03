package com.gurps.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int strength;      // ST
    private int dexterity;     // DX
    private int intelligence;  // IQ
    private int health;        // HT
    private int pointsTotal;   // общий бюджет очков
    private int pointsSpent;   // потрачено очков

    @OneToMany(mappedBy = "character", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Trait> traits = new ArrayList<>();

    @OneToMany(mappedBy = "character", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Skill> skills = new ArrayList<>();

    // Конструкторы
    public Character() {
        this.strength = 10;
        this.dexterity = 10;
        this.intelligence = 10;
        this.health = 10;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getStrength() { return strength; }
    public void setStrength(int strength) {
        this.strength = strength;
        this.pointsSpent += (strength - 10) * 10;
    }
    public void resetStrength() {
        this.pointsSpent -= (this.strength - 10) * 10;
        this.strength = 10;
    }

    public int getDexterity() { return dexterity; }
    public void setDexterity(int dexterity) {
        this.dexterity = dexterity;
        this.pointsSpent += (dexterity - 10) * 20;
    }
    public void resetDexterity() {
        this.pointsSpent -= (this.dexterity - 10) * 20;
        this.dexterity = 10;
    }

    public int getIntelligence() { return intelligence; }
    public void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
        this.pointsSpent += (intelligence - 10) * 20;
    }
    public void resetIntelligence() {
        this.pointsSpent -= (this.intelligence - 10) * 20;
        this.intelligence = 10;
    }

    public int getHealth() { return health; }
    public void setHealth(int health) {
        this.health = health;
        this.pointsSpent += (health - 10) * 10;
    }
    public void resetHealth() {
        this.pointsSpent -= (this.health - 10) * 10;
        this.health = 10;
    }

    public int getPointsTotal() { return pointsTotal; }
    public void setPointsTotal(int pointsTotal) { this.pointsTotal = pointsTotal; }

    public int getPointsSpent() { return pointsSpent; }

    public int getEffectivePoints() { return pointsTotal - pointsSpent; }

    public List<Trait> getTraits() { return traits; }
    public void addTrait(Trait trait) {
        this.traits.add(trait);
        this.pointsSpent += trait.getCost();
    }
    public void addTrait(Trait trait, int level) {
        trait.setLevel(level);
        this.pointsSpent += trait.getCost();
    }

    public List<Skill> getSkills() { return skills; }
    public void setSkills(Skill skill) { this.skills.add(skill); }
}

