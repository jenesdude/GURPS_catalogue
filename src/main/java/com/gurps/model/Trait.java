package com.gurps.model;

import jakarta.persistence.*;

@Entity
public class Trait {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "definition_id")
    private TraitDefinition definition;

    @ManyToOne
    @JoinColumn(name = "character_id")
    private Character character;

    private String name;
    private int cost;           // стоимость в очках (может быть отрицательной для недостатков)
    private int level;
    private String description;
    private TraitType type;

    public Trait() { }

    public Trait(TraitDefinition traitDefinition) {
        this.definition = traitDefinition;
        this.name = definition.getName();
        this.cost = definition.getCost();
        this.level = 0;
        this.description = definition.getDescription();
        this.type = definition.getType();
    }

    public Long getId() { return id; }

    public TraitDefinition getDefinition() { return definition; }

    public String getName() { return name; }

    public int getCost() { return cost; }

    public int getLevel() { return level; }
    public void setLevel(int level) {
        if (this.definition.getMaxLevel() != 0  // is levelable
                && this.definition.getMaxLevel() <= level
                && level > 0) {
            this.level = level;
            this.cost = this.definition.getCost() * level;
        }
    }

    public String getDescription() { return description; }

    public TraitType getType() { return type; }
}