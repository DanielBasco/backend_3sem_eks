package app.Populator;

import app.entities.Candidate;
import app.entities.Skill;
import app.entities.SpecificSkill;

public class Populator {

    Candidate candidate = Candidate.builder()
            .name("Daniel")
            .phone("50402020")
            .educationBackground("Programming security 1 year")
            .build();

    Skill skill = Skill.builder()
            .name("MySQL")
            .specificSkill(SpecificSkill.DB)
            .description("Adding roles to members")
            .build();

}
