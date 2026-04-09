package ebassignment3.crud_api;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "characters")
public class Character {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long characterId;

  @Column(nullable = false)
  public String name;

  @Column(nullable = false)
  private String description;
  private String universe;
  private String team;
  private String imageUrl;

  public Character() {
  }

  public Character(String name, String description, String universe, String team, String imageUrl) {
    this.name = name;
    this.description = description;
    this.universe = universe;
    this.team = team;
    this.imageUrl = imageUrl;
  }

  public Character(Long characterId, String name, String description, String universe, String team, String imageUrl) {
    this.characterId = characterId;
    this.name = name;
    this.description = description;
    this.universe = universe;
    this.team = team;
    this.imageUrl = imageUrl;
  }

  public Long getCharacterId() {
    return characterId;
  }

  public void setCharacterId(Long characterId) {
    this.characterId = characterId;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getUniverse() {
    return universe;
  }

  public void setUniverse(String universe) {
    this.universe = universe;
  }

  public String getTeam() {
      return team;
  }

  public void setTeam(String team) {
      this.team = team;
  }

  public String getImageUrl() {
    return imageUrl;
  }

  public void setImageUrl(String imageUrl) {
      this.imageUrl = imageUrl;
  }

}