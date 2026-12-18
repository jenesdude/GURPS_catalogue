package com.gurps.service;

import com.gurps.model.Attribute;
import com.gurps.model.Character;
import org.springframework.stereotype.Service;

@Service
public class PointCalculator {

    public static int calculateAttributePoints(Character character) {
        int attributePoints = 0;
        for (Attribute attribute: Attribute.values()) {
            attributePoints += calculateAttributeCost(character.getAttribute(attribute), attribute);
        }
        return attributePoints;
    }

    private static int calculateAttributeCost(int value, Attribute attribute) {
        switch (attribute) {
            case ST, HT -> { return (value - 10) * 10; }
            case DX, IQ -> { return (value - 10) * 20; }
            case HP -> { return (value - 10) * 2; }
            case Will, Per -> { return (value - 10) * 5; }
            case FP -> { return (value - 10) * 3; }
        }
        return 0;
    }

    public static int calculateTotalSpent(Character character) {
        int attributePoints = calculateAttributePoints(character);
        return attributePoints;
    }
}