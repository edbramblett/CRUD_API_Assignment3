package ebassignment3.crud_api;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class CharacterUiController {

    private final CharacterService characterService;

    public CharacterUiController(CharacterService characterService) {
        this.characterService = characterService;
    }

    @GetMapping({"", "/", "/home", "/index", "/character-list", "/characters"})
    public String home(Model model) {
        model.addAttribute("charactersList", characterService.getAllCharacters());
        model.addAttribute("title", "All Characters");
        return "character-list";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "About");
        return "about";
    }

    @GetMapping("/details/{id}")
    public String getCharacterById(@PathVariable Long id, Model model) {
        Character character = characterService.getCharacterById(id);
        if (character != null) {
            model.addAttribute("character", character);
            model.addAttribute("title", "Character Details");
            return "character-details";
        } else {
            model.addAttribute("errorMessage", "Character not found");
            model.addAttribute("title", "Error");
            return "error";
        }
    }

    @GetMapping("/universe/{universe}")
    public String getCharactersByUniverse(@PathVariable String universe, Model model) {
        model.addAttribute("charactersList", characterService.getCharactersByUniverse(universe));
        model.addAttribute("title", "Universe: " + universe);
        return "character-list";
    }

    @GetMapping("/search")
    public String searchCharacters(@RequestParam String name, Model model) {
        model.addAttribute("charactersList", characterService.searchCharactersByName(name));
        model.addAttribute("title", "Search Results for: " + name);
        return "character-list";
    }

    @GetMapping("/team/{team}")
    public String getCharacterByTeam(@PathVariable String team, Model model) {
        Character character = characterService.getCharacterByTeam(team);
        if (character != null) {
            model.addAttribute("character", character);
            model.addAttribute("title", "Team: " + team);
            return "character-details";
        } else {
            model.addAttribute("errorMessage", "Character not found");
            model.addAttribute("title", "Error");
            return "error";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteCharacter(@PathVariable Long id) {
        characterService.deleteCharacter(id);
        return "redirect:/characters";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("character", new Character());
        model.addAttribute("title", "Create Character");
        return "create-character";
    }

    @PostMapping("/characters")
    public String addCharacter(Character character) {
        Character newCharacter = characterService.createCharacter(character);
        if (newCharacter != null) {
            return "redirect:/details/" + newCharacter.getCharacterId();
        } else {
            return "redirect:/add?error=true";
        }
    }

    @GetMapping("/characters/update/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        Character character = characterService.getCharacterById(id);
        if (character != null) {
            model.addAttribute("character", character);
            model.addAttribute("title", "Update Character");
            return "update-character";
        } else {
            model.addAttribute("errorMessage", "Character not found");
            model.addAttribute("title", "Error");
            return "error";
        }
    }

    @PostMapping("/characters/update/{id}")
    public String updateCharacter(@PathVariable Long id, Character updatedCharacter) {
        Character character = characterService.updateCharacter(id, updatedCharacter);
        if (character != null) {
            return "redirect:/details/" + character.getCharacterId();
        } else {
            return "redirect:/characters/update/" + id + "?error=true";
        }
    }
}