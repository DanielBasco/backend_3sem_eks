package app.dtos;

import lombok.Data;

import java.util.List;

@Data
public class CandidateDTO {

    private long id;
    private String name;
    private String phone;
    private String email;
    private String educationBackground;
    private List<Long> skillIds;

}
