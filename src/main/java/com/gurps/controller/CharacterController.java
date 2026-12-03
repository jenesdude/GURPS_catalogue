package com.gurps.controller;

import com.gurps.model.Character;
import com.gurps.service.CharacterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/characters")
public class CharacterController {
    private final CharacterService characterService;

    public CharacterController(CharacterService characterService) {
        this.characterService = characterService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/characters";
    }

    @GetMapping
    public String listCharacters(Model model) {
        model.addAttribute("characters", characterService.getAllCharacters());
        return "index";
    }

    @PostMapping
    public String saveCharacter(@ModelAttribute("character") Character character) {
        Character saved = characterService.save(character);
        return "redirect:/characters/" + saved.getId();
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("character", new Character());
        return "character-form";
    }

    @GetMapping("/{id}")
    public String viewCharacter(@PathVariable("id") Long id, Model model) {
        Optional<Character> characterOpt = characterService.getCharacterById(id);
        if (characterOpt.isEmpty()) {
            return "redirect:/characters";
        }
        Character character = characterOpt.get();
        model.addAttribute("character", character);
        return "character-view";
    }

    @PostMapping("/{id}")
    public String updateCharacter(@PathVariable("id") Long id, @ModelAttribute Character character) {
        character.setId(id);
        characterService.save(character);
        return "redirect:/characters/" + id;
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        return characterService.getCharacterById(id)
                .map(character -> {
                    model.addAttribute("character", character);
                    return "character-form";
                })
                .orElse("redirect:/characters");
    }
}