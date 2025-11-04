package app.dtos;

import app.entities.Skill;
import lombok.Data;

import java.util.List;

@Data
public class CandidateDTO {

    private long id;
    private String name;
    private String phone;
    private String educationBackground;
    private List<SkillDTO> skills;

}
