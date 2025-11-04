package app.daos;

import app.entities.Candidate;
import app.entities.SpecificSkill;
import app.exceptions.DatabaseException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;

public class CandidateDAO implements IDAO<Candidate, Long> {

    private EntityManagerFactory emf;

    public CandidateDAO(EntityManagerFactory emf_) {
        this.emf = emf_;
    }

    @Override
    public List<Candidate> getAll() {
        try (EntityManager em = emf.createEntityManager()) {
            List<Candidate> candidates = em.createQuery("SELECT c FROM Candidate c", Candidate.class).getResultList();
            if (candidates.isEmpty()) {
                throw new EntityNotFoundException("No Candidate found");
            }
            return candidates;
        } catch (Exception e) {
            throw new DatabaseException("Error getting all candidates in DB");
        }
    }

    @Override
    public Candidate getById(Long id) {
        try (EntityManager em = emf.createEntityManager()) {
            Candidate foundCandidate = em.find(Candidate.class, id);
            if (foundCandidate == null) {
                throw new EntityNotFoundException("Candidate not found");
            }
            return foundCandidate;
        } catch (Exception e) {
            throw new DatabaseException("Error getting candidate in DB with id " + id);
        }
    }

    @Override
    public Candidate create(Candidate candidate) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            if (candidate == null) {
                throw new EntityNotFoundException("Could not create: Candidate not found");
            }
            em.persist(candidate);
            em.getTransaction().commit();
            return candidate;
        } catch (Exception e) {
            throw new DatabaseException("Error creating candidate in DB");
        }
    }

    @Override
    public Candidate update(Candidate candidate) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            Candidate foundCandidate = em.find(Candidate.class, candidate.getId());
            if (foundCandidate == null) {
                throw new EntityNotFoundException("Could not update: Candidate not found");
            }
            foundCandidate.setName(candidate.getName());
            foundCandidate.setPhone(candidate.getPhone());
            foundCandidate.setEducationBackground(candidate.getEducationBackground());

            //Her håndtere jeg skills relation til update
            if (candidate.getSkills().isEmpty()) {
                em.getTransaction().commit();
                return foundCandidate;
            } else {
                candidate.getSkills().forEach(skill -> foundCandidate.addSkill(skill));
                em.getTransaction().commit();
                return foundCandidate;
            }
        } catch (Exception e) {
            throw new DatabaseException("Error updating candidate in DB");
        }

    }

    @Override
    public boolean delete(Long id) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            Candidate foundCandidate = em.find(Candidate.class, id);
            if (foundCandidate == null) {
                throw new EntityNotFoundException("Could not delete: Candidate not found");
            }
            em.remove(foundCandidate);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            throw new DatabaseException("Error deleting candidate in DB with id " + id);
        }
    }
}


