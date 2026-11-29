package com.gurps.model;

import jakarta.persistence.*;

@Entity
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "definition_id")
    private SkillDefinition definition;

    @ManyToOne
    @JoinColumn(name = "character_id")
    private Character character;

    private String name;
    private int cost;
    private int baseLevel;
    private Attribute attribute;
    private SkillDifficulty difficulty;
    private String description;

    public Skill() { }

    public Skill(SkillDefinition skillDefinition) {
        this.definition = skillDefinition;
        this.name = definition.getName();
        this.cost = 0;
        this.baseLevel = 0;
        this.attribute = definition.getAttribute();
        this.difficulty = definition.getDifficulty();
        this.description = definition.getDescription();
    }

    public Long getId() { return id; }

    public SkillDefinition getDefinition() { return definition; }

    public String getName() { return name; }

    public int getCost() { return cost; }

    public int getBaseLevel() { return baseLevel; }
    public void setBaseLevel(int level) {
        if (level >= 3 && level <= 30) {
            this.baseLevel = level;
            this.cost = 0;
//            this.cost = Skill Cost Table
        }
    }

    public Attribute getAttribute() { return attribute; }

    public SkillDifficulty getDifficulty() { return difficulty; }

    public String getDescription() { return description; }
}