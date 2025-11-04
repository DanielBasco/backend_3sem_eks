package app.dtos;

import app.entities.SpecificSkill;
import lombok.Data;

@Data
public class SkillDTO {

    private long id;
    private String name;
    private SpecificSkill specificSkill;
    private String description;

}
