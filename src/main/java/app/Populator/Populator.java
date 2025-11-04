package app.Populator;

import app.config.HibernateConfig;
import app.daos.CandidateDAO;
import app.daos.SkillDAO;
import app.entities.Candidate;
import app.entities.Skill;
import app.entities.SpecificSkill;

public class Populator {

    public Candidate getCandidate1(){
        Candidate candidate1 = Candidate.builder()
                .name("Karl")
                .phone("40506070")
                .educationBackground("Programming c++ 1 year")
                .build();
        return candidate1;
    }

    public Candidate getCandidate2(){
        Candidate candidate2 = Candidate.builder()
           .name("Malthe")
                .phone("10102020")
                .educationBackground("Basement programming for 2 years")
                .build();
        return candidate2;
    }

    public Skill getSkill1(){
        Skill skill1 = Skill.builder()
                .name("Framework master")
                .specificSkill(SpecificSkill.FRAMEWORK)
                .description("Frameworks")
                .build();
        return skill1;
    }

    public Skill getSkill2(){
        Skill skill2 = Skill.builder()
                .name("Testing Pro")
                .specificSkill(SpecificSkill.TESTING)
                .description("Integration Tester")
                .build();
        return skill2;
    }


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
