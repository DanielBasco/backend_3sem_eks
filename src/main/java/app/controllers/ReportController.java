package app.controllers;

import app.config.HibernateConfig;
import app.daos.CandidateDAO;
import app.dtos.CandidateTopDataDTO;
import app.dtos.DataDTO;
import app.dtos.ListDataDTO;
import app.entities.Candidate;
import app.exceptions.ApiException;
import app.mappers.CandidateMapper;
import app.services.ApiServices;
import io.javalin.http.Context;
import jakarta.persistence.EntityManagerFactory;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class ReportController {

    EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();
    CandidateDAO candidateDAO = new CandidateDAO(emf);
    ApiServices apiServices = new ApiServices();

    public void getTopTalent(Context ctx){
        try {
            //US 6 External api
            List<Candidate> candidates = candidateDAO.getAll();
            ListDataDTO listDataDTO = apiServices.fetchDataFromAPI();

            //Collection all candidates with their highest popularity
            List<CandidateTopDataDTO> candidateTopDataDTOS = candidates.stream().
                    map(candidate -> {
                        DataDTO dataDTO = listDataDTO.getData().stream().
                                filter(dto -> candidate.getSkills() != null &&
                                        candidate.getSkills().stream().anyMatch(
                                                skill -> skill.getSpecificSkill().name().equalsIgnoreCase(dto.getCategoryKey())))
                                .max(Comparator.comparingInt(DataDTO::getPopularityScore)).orElse(null);

                        CandidateTopDataDTO candidateTopDataDTO = new CandidateTopDataDTO();
                        candidateTopDataDTO.setCandidate(CandidateMapper.toDTO(candidate));
                        candidateTopDataDTO.setDataDTO(dataDTO);
                        return candidateTopDataDTO;
                    }).toList();

                //Finding the highest popularity from our list we gathered before
                CandidateTopDataDTO toptalent = candidateTopDataDTOS.stream()
                                .filter(dto -> dto.getDataDTO() != null)
                                        .max(Comparator.comparingInt(
                                                dto -> dto.getDataDTO().getPopularityScore())).orElse(null);
                    //Putting it in a hashmap so we only send candidate id and popularity
                    HashMap<Long, Integer> result = new HashMap<>();
                    result.put(toptalent.getCandidate().getId(), toptalent.getDataDTO().getPopularityScore());

            ctx.status(200).json(result);

        } catch (Exception e){
            throw new ApiException(500, "Failed to get top talent: "+ e.getMessage());
        }
    }

}
