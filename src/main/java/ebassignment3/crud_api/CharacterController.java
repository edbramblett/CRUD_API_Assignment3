package ebassignment3.crud_api;

import java.util.Collection;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/characters")
public class CharacterController {

  private final CharacterService characterService;

  public CharacterController(CharacterService characterService) {
    this.characterService = characterService;
  }

  /**
   * Endpoint to retrieve all students.
   *
   * @return ResponseEntity containing a collection of all students.
   */
  @GetMapping("/")
  public ResponseEntity<Collection<Character>> getAllCharacters() {
    return ResponseEntity.ok(characterService.getAllCharacters());
  }

  /**
   * Endpoint to retrieve a character by their ID.
   *
   * @param id The ID of the character to retrieve.
   * @return ResponseEntity containing the character if found, or a 404 Not Found
   *         status if not found.
   */
  @GetMapping("/{id}")
  public ResponseEntity<Character> getCharacterById(@PathVariable Long id) {
    Character character = characterService.getCharacterById(id);
    if (character != null) {
      return ResponseEntity.ok(character);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  /**
   * Endpoint to create a new character.
   *
   * @param character The character object to create, provided in the request body.
   * @return ResponseEntity containing the created character if successful, or a 404
   *         Not Found status if creation fails.
   */
  @PostMapping("/")
  public ResponseEntity<Character> createCharacter(@RequestBody Character character) {
    Character createdCharacter = characterService.createCharacter(character);
    if (createdCharacter != null) {
      return ResponseEntity.ok(createdCharacter);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  /**
   * Endpoint to retrieve characters by their universe.
   *
   * @param universe The universe to filter characters by, provided as a path variable.
   * @return ResponseEntity containing a collection of characters with the specified
   *         universe.
   */
  @GetMapping("/universe/{universe}")
  public ResponseEntity<Collection<Character>> getCharactersByUniverse(@PathVariable String universe) {
    return ResponseEntity.ok(characterService.getCharactersByUniverse(universe));
  }

  /**
   * Endpoint to search for characters by name.
   *
   * @param name The name to search for, provided as a request parameter.
   * @return ResponseEntity containing a collection of characters that match the
   *         search criteria.
   */
  @GetMapping("/search")
  public ResponseEntity<Collection<Character>> searchCharactersByName(@RequestParam(required = false) String name) {
    List<Character> characters;
    if (name != null) {
      characters = characterService.searchCharactersByName(name);
    } else {
      characters = characterService.getAllCharacters();
    }
    return ResponseEntity.ok(characters);
  }

  /**
   * Endpoint to retrieve a character by their role.
   *
   * @param role The role to filter characters by, provided as a path variable.
   * @return ResponseEntity containing the character if found, or a 404 Not Found
   *         status if not found.
   */
  @GetMapping("/role/{role}")
  public ResponseEntity<Character> getCharacterByRole(@PathVariable String role) {
    Character character = characterService.getCharacterByRole(role);
    if (character != null) {
      return ResponseEntity.ok(character);
    } else {
      return ResponseEntity.notFound().build();
    }
  }


  /**
   * Endpoint to search for students by name. If the name parameter is provided,
   * it will return students whose names contain the specified value. If the name
   * parameter is not provided, it will return all students.
   *
   * @param name The name to search for, provided as a request parameter. This
   *             parameter is optional.
   * @return ResponseEntity containing a collection of students that match the
   *         search criteria, or all students if no name is provided.
   */
  @GetMapping("/search")
  public ResponseEntity<Collection<Character>> searchStudentsByName(@RequestParam(required = false) String name) {
    List<Character> characters;
    if (name != null) {
      characters = characterService.searchCharactersByName(name);
    } else {
      characters = characterService.getAllCharacters();
    }
    return ResponseEntity.ok(characters);
  }

  /**
   * Endpoint to retrieve a character by their role.
   *
   * @param role The role of the character to retrieve, provided as a
   *             path variable.
   * @return ResponseEntity containing the character if found, or a 404 Not Found
   *         status if not found.
   */
  @GetMapping("/role/{role}")
  public ResponseEntity<Character> getCharacterByRole(@PathVariable String role) {
    Character character = characterService.getCharacterByRole(role);
    if (character != null) {
      return ResponseEntity.ok(character);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  /**
   * Endpoint to update an existing character by their ID.
   *
   * @param id              The ID of the character to update, provided as a path
   *                        variable.
   * @param updatedCharacter The updated character object, provided in the request
   *                         body.
   * @return ResponseEntity containing the updated character if successful, or a 404
   *         Not Found status if the character to update is not found.
   */
  @PutMapping("/{id}")
  public ResponseEntity<Character> updateCharacter(@PathVariable Long id, @RequestBody Character updatedCharacter) {
    Character character = characterService.updateCharacter(id, updatedCharacter);
    if (character != null) {
      return ResponseEntity.ok(character);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  /**
   * Endpoint to delete a character by their ID.
   *
   * @param id The ID of the character to delete, provided as a path variable.
   * @return ResponseEntity with no content if deletion is successful, or a 404
   *         Not Found status if the character to delete is not found.
   */
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteCharacter(@PathVariable Long id) {
    characterService.deleteCharacter(id);
    return ResponseEntity.noContent().build();
  }

}