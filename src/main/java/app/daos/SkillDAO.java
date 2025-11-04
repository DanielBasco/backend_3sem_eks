package app.daos;

import app.entities.Skill;
import app.exceptions.DatabaseException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;

public class SkillDAO implements IDAO<Skill, Long>{

    private EntityManagerFactory emf;

    public SkillDAO(EntityManagerFactory emf_) {
        this.emf = emf_;
    }

    @Override
    public List<Skill> getAll() {
        try(EntityManager em = emf.createEntityManager()) {
            List<Skill> skills = em.createQuery("SELECT s FROM Skill s", Skill.class).getResultList();
            if(skills.isEmpty()) { throw new EntityNotFoundException("No skills found from DB");
            }
            return skills;
        } catch (Exception e) {
            throw new DatabaseException("Error getting all skills from DB");
        }
    }

    @Override
    public Skill getById(Long id) {
        try(EntityManager em = emf.createEntityManager()) {
            Skill skill = em.find(Skill.class, id);
            if(skill == null) { throw new EntityNotFoundException("Skill with id " + id + " not found"); }
            return skill;
        } catch (Exception e) {
            throw new DatabaseException("Error getting skill with id " + id+" from DB");
        }
    }

    @Override
    public Skill create(Skill skill) {
        try(EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            if(skill == null) { throw new EntityNotFoundException("Could not create: Skill not found"); }
            em.persist(skill);
            em.getTransaction().commit();
            return skill;
        } catch (Exception e) {
            throw new DatabaseException("Error creating skill from DB");
        }
    }

    @Override
    public Skill update(Skill skill) {
        try(EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            if(skill == null) { throw new EntityNotFoundException("Could not update: Skill not found"); }
            Skill foundSkill = em.find(Skill.class, skill.getId());
            foundSkill.setName(skill.getName());
            foundSkill.setSpecificSkill(skill.getSpecificSkill());
            foundSkill.setDescription(skill.getDescription());

            //Håndtere candidate relation her
            if(skill.getCandidates().isEmpty()){
                em.getTransaction().commit();
                return foundSkill;
            } else {
                skill.getCandidates().forEach(candidate -> foundSkill.addCandidate(candidate));
                em.getTransaction().commit();
                return foundSkill;
            }
        } catch (Exception e) {
            throw new DatabaseException("Could not update skill from DB");
        }
    }

    @Override
    public boolean delete(Long id) {
        try(EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            Skill foundSkill = em.find(Skill.class, id);
            if(foundSkill == null) { throw new EntityNotFoundException("Skill with id " + id + " not found"); }
            em.remove(foundSkill);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            throw new DatabaseException("Could not delete skill from DB");
        }
    }
}
