package app.daos;

import app.Populator.Populator;
import app.config.HibernateConfig;
import app.entities.Candidate;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CandidateDAOTest {

    public static EntityManagerFactory emf;
    public static CandidateDAO candidateDAO;
    public static Populator populator;

    @BeforeAll
    static void startUp(){
        emf = HibernateConfig.getEntityManagerFactoryForTest();
        candidateDAO = new CandidateDAO(emf);
        populator = new Populator();
    }

    @BeforeEach
    void cleanDatabase() {
        candidateDAO.getAll().forEach(t -> candidateDAO.delete(t.getId()));
    }

    @Test
    void getAll() {

        Candidate candidate1 = candidateDAO.create(populator.getCandidate1());
        Candidate candidate2 = candidateDAO.create(populator.getCandidate2());

        List<Candidate> dbList =  candidateDAO.getAll();
        List<Candidate> candidateList = new ArrayList<>();
        candidateList.add(candidate1);
        candidateList.add(candidate2);

        assertEquals(candidateList.size(), dbList.size());

    }

    @Test
    void getById() {
    }

    @Test
    void create() {
    }

    @Test
    void update() {
    }

    @Test
    void delete() {
    }
}