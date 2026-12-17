package com.gurps.service;

import com.gurps.model.Character;
import com.gurps.repository.CharacterRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;

@Service
public class CharacterService {
    private final CharacterRepository repository;

    public CharacterService(CharacterRepository repository) {
        this.repository = repository;
    }

    public Character save(Character character) {
        character.recalculateSecondaryBonuses();
        int spent = PointCalculator.calculateTotalSpent(character);
        character.setPointsSpent(spent);

        return repository.save(character);
    }

    public Optional<Character> getCharacterById(Long id) {
        return repository.findById(id);
    }

    public List<Character> getAllCharacters() {
        return repository.findAll();
    }
}