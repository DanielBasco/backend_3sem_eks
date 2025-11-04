package app.Populator;

import app.config.HibernateConfig;
import app.daos.SkillDAO;
import app.entities.Candidate;
import app.entities.Skill;
import app.entities.SpecificSkill;

public class Populator {

    public static void main(String[] args) {
        Candidate candidate = Candidate.builder()
                .name("Daniel")
                .phone("50402020")
                .educationBackground("Programming security 1 year")
                .build();

        Skill skill1 = Skill.builder()
                .name("MySQL")
                .specificSkill(SpecificSkill.DB)
                .description("Adding roles to members")
                .build();

        Skill skill2 = Skill.builder()
                .name("Python")
                .specificSkill(SpecificSkill.PROG_LANG)
                .description("Python pro")
                .build();

        SkillDAO skillDAO = new SkillDAO(HibernateConfig.getEntityManagerFactory());
        skillDAO.create(skill1);
        skillDAO.create(skill2);


    }

}
