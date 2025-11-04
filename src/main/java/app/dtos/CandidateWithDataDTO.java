package app.dtos;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;


@Getter
@Setter
@ToString
public class CandidateWithDataDTO {
    private CandidateDTO candidate;
    private List<DataDTO> dataDTOs;
}
