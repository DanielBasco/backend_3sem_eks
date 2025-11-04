package app.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private SpecificSkill specificSkill;
    private String description;

    @ManyToMany(mappedBy = "skills", fetch = FetchType.EAGER)
    private Set<Candidate> candidates;

    public Skill addCandidate(Candidate candidate) {
        if(candidates == null) {
            return this;
        }
        candidates.add(candidate);
        candidate.getSkills().add(this);
        return this;
    }


    public Skill removeCandidate(Candidate candidate) {
        if(candidates == null) {
            return this;
        }
        candidates.remove(candidate);
        candidate.getSkills().remove(this);
        return this;
    }

}
