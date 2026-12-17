package com.gurps.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    private int strength = 10;
    private int dexterity = 10;
    private int intelligence = 10;
    private int health = 10;

    private int willBonus = 0;
    private int perBonus = 0;
    private int hpBonus = 0;
    private int fpBonus = 0;
    private double speedBonus = 0;
    private int moveBonus = 0;

    private int technologyLevel = 4;

    @Enumerated(EnumType.STRING)
    private Appearance appearance = Appearance.Average;

    private int pointsTotal = 100;   // общий бюджет очков
    private int pointsSpent = 0;   // потрачено очков

    @OneToMany(mappedBy = "character", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Trait> traits = new ArrayList<>();

    @OneToMany(mappedBy = "character", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Skill> skills = new ArrayList<>();

    // Конструкторы
    public Character() {}

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getStrength() { return strength; }
    public void setStrength(int strength) { this.strength = strength; }

    public int getDexterity() { return dexterity; }
    public void setDexterity(int dexterity) { this.dexterity = dexterity; }

    public int getIntelligence() { return intelligence; }
    public void setIntelligence(int intelligence) { this.intelligence = intelligence; }

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int calculatePointsSpent() {
        int spent = 0;

        spent += (strength - 10) * 10;
        spent += (dexterity - 10) * 20;
        spent += (intelligence - 10) * 20;
        spent += (health - 10) * 10;

        spent += willBonus * 2;
        spent += perBonus * 2;
        spent += hpBonus * 2;
        spent += fpBonus * 2;
        spent += (int) (speedBonus * 25);
        spent += moveBonus * 5;

        spent += traits.stream().mapToInt(Trait::getCost).sum();
        spent += skills.stream().mapToInt(Skill::getCost).sum();

        return spent;
    }

    public int getHitPoints() { return strength + hpBonus; }
    public void setHitPoints(int hitPointsValue) { hpBonus = hitPointsValue - strength; }

    public int getWill() { return intelligence + willBonus; }
    public void setWill(int willValue) { willBonus = willValue - intelligence; }

    public int getPerception() { return intelligence + perBonus; }
    public void setPerception(int perValue) { perBonus = perValue - intelligence; }

    public int getFatiguePoints() { return health + fpBonus; }
    public void setFatiguePoints(int fatiguePointsValue) { fpBonus = fatiguePointsValue - health; }

    public double getBasicSpeed() {
        return (health + dexterity) / 4.0 + speedBonus;
    }
    public void setBasicSpeed(double basicSpeedValue) { speedBonus = basicSpeedValue - ((health + dexterity) / 4.0); }

    public int getBasicMove() {
        return (int) Math.floor(getBasicSpeed()) + moveBonus;
    }
    public void setBasicMove(int basicMoveValue) { moveBonus = basicMoveValue - (int) Math.floor(getBasicSpeed()); }

//    public int getTechnologyLevel() { return technologyLevel; }
//    public void setTechnologyLevel(int technologyLevel) { this.technologyLevel = technologyLevel; }

    public int getAttribute(Attribute attr) {
        return switch (attr) {
            case ST -> strength;
            case DX -> dexterity;
            case IQ -> intelligence;
            case HT -> health;
            case HP -> getHitPoints();
            case Will -> getWill();
            case Per -> getPerception();
            case FP -> getFatiguePoints();
            // case TL -> getTechnologyLevel();
        };
    }

    public void setAttribute(Attribute attribute, int value) {
        switch (attribute) {
            case ST -> strength = value;
            case DX -> dexterity = value;
            case IQ -> intelligence = value;
            case HT -> health = value;
            case HP -> setHitPoints(value);
            case Will -> setWill(value);
            case Per -> setPerception(value);
            case FP -> setFatiguePoints(value);
            // case TL -> setTechnologyLevel(value);
        }
    }

    public void resetAttribute(Attribute attribute) {
        switch (attribute) {
            case ST, DX, IQ, HT -> setAttribute(attribute, 10);
            case Will, Per -> setAttribute(attribute, intelligence);
            case HP -> setAttribute(attribute, strength);
            case FP -> setAttribute(attribute, health);
            // case TL -> technologyLevel = 4;
        }
    }

    public void recalculateSecondaryBonuses() {
        willBonus = getWill() - intelligence;
        perBonus = getPerception() - intelligence;
        hpBonus = getHitPoints() - strength;
        fpBonus = getFatiguePoints() - health;
    }

    public int getPointsTotal() { return pointsTotal; }
    public void setPointsTotal(int pointsTotal) { this.pointsTotal = pointsTotal; }

    public int getPointsSpent() { return pointsSpent; }
    public void setPointsSpent(int pointsSpent) { this.pointsSpent = pointsSpent; }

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

