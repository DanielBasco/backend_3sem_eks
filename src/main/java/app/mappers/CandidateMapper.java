package app.mappers;

import app.daos.SkillDAO;
import app.dtos.CandidateDTO;
import app.dtos.SkillDTO;
import app.entities.Candidate;

import java.util.List;

public class CandidateMapper {

    public static CandidateDTO toDTO(Candidate candidate){
        CandidateDTO candidateDTO = new CandidateDTO();
        candidateDTO.setId(candidate.getId());
        candidateDTO.setName(candidate.getName());
        candidateDTO.setPhone(candidate.getPhone());
        candidateDTO.setEducationBackground(candidate.getEducationBackground());

        //Håndtere skillId
        if(candidate.getSkills() != null && !candidate.getSkills().isEmpty()){
            List<SkillDTO> skillsDTOs = candidate.getSkills()
                    .stream().map(s -> {
                        SkillDTO skillDTO = new SkillDTO();
                        skillDTO.setId(s.getId());
                        skillDTO.setName(s.getName());
                        return skillDTO;
                    }).toList();
            candidateDTO.setSkills(skillsDTOs);
        }
        return candidateDTO;
    }


    public static Candidate toEntity(CandidateDTO candidateDTO){
        Candidate candidate = new Candidate();
        candidate.setId(candidateDTO.getId());
        candidate.setName(candidateDTO.getName());
        candidate.setPhone(candidateDTO.getPhone());
        candidate.setEducationBackground(candidateDTO.getEducationBackground());
        return candidate;
    }

}
