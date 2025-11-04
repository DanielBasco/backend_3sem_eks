package app.dtos;

import app.entities.Candidate;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class CandidateTopDataDTO {

    private CandidateDTO candidate;
    private DataDTO dataDTO;
}
