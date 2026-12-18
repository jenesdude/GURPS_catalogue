package com.gurps.model;

import jakarta.persistence.*;
import org.hibernate.annotations.MapKeyJdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

@Entity
public class SkillDefinition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int cost;

    @OneToMany(mappedBy = "definition", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Skill> skills = new ArrayList<>();

    private String description;
    private Attribute attribute;

    @Enumerated(EnumType.STRING)
    private SkillDifficulty difficulty;

//    @CollectionTable(name = "skill_default_attributes", joinColumns = @JoinColumn(name = "skill_def_id"))
//    @MapKeyEnumerated(EnumType.STRING)
//    @MapKeyJdbcTypeCode(SqlTypes.NAMED_ENUM)
//    @Column(name = "default_value")
//    private Map<Attribute, Integer> defaultAttributes = new HashMap<>();

    public SkillDefinition() { }

    public SkillDefinition(String name, int cost, SkillDifficulty difficulty, String description, Attribute attribute, Map<Attribute, Integer>defaultAttributes) {
        this.name = name;
        this.cost = cost;  // calculates based on defaultAttributes
        this.difficulty = difficulty;
        this.description = description;
        this.attribute = attribute;
//        this.defaultAttributes = defaultAttributes != null ? defaultAttributes: new HashMap<>();
    }

    public Long getId() { return id; }

    public String getName() { return name; }

    public int getCost() { return cost; }

    public Attribute getAttribute() { return this.attribute; }

    public SkillDifficulty getDifficulty() { return this.difficulty; }

//    public Map<Attribute, Integer> getDefaultAttributes() { return defaultAttributes; }
//    public void setDefaultAttributes(Map<Attribute, Integer>defaultAttributes) {
//        this.defaultAttributes = defaultAttributes;
//    }

    public String getDescription() { return this.description; }
}
