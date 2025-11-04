package app.controllers;

import app.config.HibernateConfig;
import app.daos.CandidateDAO;
import app.daos.SkillDAO;
import app.dtos.CandidateDTO;
import app.dtos.DataDTO;
import app.dtos.ListDataDTO;
import app.entities.Candidate;
import app.entities.Skill;
import app.entities.SpecificSkill;
import app.exceptions.ApiException;
import app.mappers.CandidateMapper;
import app.services.ApiServices;
import io.javalin.http.Context;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CandidateController {

    private EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();
    CandidateDAO candidateDAO = new CandidateDAO(emf);
    SkillDAO skillDAO = new SkillDAO(emf);
    ApiServices apiServices = new ApiServices();


    public void create(Context ctx){
        try{

            CandidateDTO candidateDTO = ctx.bodyAsClass(CandidateDTO.class);

            Candidate candidate = candidateDAO.create(CandidateMapper.toEntity(candidateDTO));

            ctx.status(201).json(CandidateMapper.toDTO(candidate));

        } catch (Exception e){
            throw new ApiException(400, e.getMessage());
        }
    }

    public void getAll(Context ctx){
        try{
            List<Candidate> candidates = candidateDAO.getAll();
            List<Candidate> matchedCandidates = new ArrayList<>();

            //Us4 get candidates by category
            String categoryParam = ctx.queryParam("category");
            if(categoryParam != null){
                try{
                    SpecificSkill specificSkill = SpecificSkill.valueOf(categoryParam.toUpperCase());

                    candidates.forEach(candidate->{
                        if(candidate.getSkills() != null && candidate.getSkills().stream().
                                anyMatch(skill -> skill.getSpecificSkill() == specificSkill)) {
                            matchedCandidates.add(candidate);
                        }
                    });

                    if(!matchedCandidates.isEmpty()){
                        candidates =  matchedCandidates;
                    }

                } catch (IllegalArgumentException e){
                    throw new ApiException(400, "Invalid category");
                }
            }

            List<CandidateDTO> candidateDTOS = candidates.
                    stream().map(c -> CandidateMapper.toDTO(c)).toList();

            ctx.status(200).json(candidateDTOS);
        } catch (Exception e){
            throw new ApiException(400, e.getMessage());
        }
    }

    public void getById(Context ctx){
        try {
            Long id = Long.parseLong(ctx.pathParam("id"));
            Candidate candidate = candidateDAO.getById(id);

            //US 5 External api
            ListDataDTO listDataDTO = apiServices.fetchDataFromAPI();
            List<DataDTO> dataDTO = listDataDTO.getData().stream().
                   filter(dto -> candidate.getSkills() != null && candidate.getSkills().stream().
                           anyMatch(skill -> skill.getSpecificSkill().name().equalsIgnoreCase(dto.getCategoryKey()))).toList();

            Map<CandidateDTO, List<DataDTO>> result = new HashMap<>();
            result.put(CandidateMapper.toDTO(candidate), dataDTO);

            ctx.status(200).json(result);
        } catch (Exception e){
            throw new ApiException(400, e.getMessage());
        }
    }

    public void update(Context ctx){
        try {
            Long id = Long.parseLong(ctx.pathParam("id"));
            CandidateDTO candidateDTO = ctx.bodyAsClass(CandidateDTO.class);

            Candidate candidate = candidateDAO.getById(id);
            candidate.setName(candidateDTO.getName());
            candidate.setPhone(candidateDTO.getPhone());
            candidate.setEducationBackground(candidateDTO.getEducationBackground());
            Candidate updatedCandidate = candidateDAO.update(candidate);

            ctx.status(200).json(CandidateMapper.toDTO(updatedCandidate));

        } catch (Exception e){
            throw new ApiException(400, e.getMessage());
        }
    }

    public void delete(Context ctx){
        try {
            Long id = Long.parseLong(ctx.pathParam("id"));
            Candidate candidate = candidateDAO.getById(id);
            candidateDAO.delete(id);
            ctx.status(200).json(CandidateMapper.toDTO(candidate));
        } catch (Exception e){
            throw new ApiException(400, e.getMessage());
        }
    }

    public void addSkillToCandidate(Context ctx){
        try{
            long candidateId = Long.parseLong(ctx.pathParam("candidateId"));
            Candidate candidate = candidateDAO.getById(candidateId);

            long skillId = Long.parseLong(ctx.pathParam("skillId"));
            Skill skill = skillDAO.getById(skillId);

            skill.addCandidate(candidate);
            candidate.addSkill(skill);
            candidateDAO.update(candidate);

            ctx.status(204).result("Added skill to candidate");
        } catch (Exception e){
            throw new ApiException(400, e.getMessage());
        }
    }

    public void findCandidatesBySkill(Context ctx){



    }

}
