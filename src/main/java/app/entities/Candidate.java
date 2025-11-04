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
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String phone;
    private String educationBackground;

    @ManyToMany(cascade =  {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.EAGER)
    @JoinTable(
            name = "candidate_skill",
            joinColumns = @JoinColumn(name = "candidate_id"),
            inverseJoinColumns = @JoinColumn(name = "skill_id")
    )
    private Set<Skill> skills;

    public Candidate addSkill(Skill skill) {
        if(skill == null)
            return this;

        skills.add(skill);
        skill.getCandidates().add(this);
        return this;
    }

    public Candidate removeSkill(Skill skill) {
        if(skill == null)
            return this;
        skills.remove(skill);
        skill.getCandidates().remove(this);
        return this;
    }

}
