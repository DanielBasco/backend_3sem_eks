package app.daos;

import app.Populator.Populator;
import app.config.ApplicationConfig;
import app.config.HibernateConfig;
import io.restassured.RestAssured;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class CandidateEndpoints {

    public static EntityManagerFactory emf;
    public static ApplicationConfig app;
    public static CandidateDAO candidateDAO;
    public static Populator populator;

    @BeforeAll
    static void startUp(){
        emf = HibernateConfig.getEntityManagerFactoryForTest();
        app = ApplicationConfig.startServer(7076);
        RestAssured.baseURI = "http://localhost:7076/api/v1";
        candidateDAO = new CandidateDAO(emf);
        populator = new Populator();
    }

    @BeforeEach
    void cleanDatabase() {
        candidateDAO.getAll().forEach(t -> candidateDAO.delete(t.getId()));
    }

    @Test
    void createAndGetById(){

        //Testing create/POST and extracting the id from the creation
        int id =
                given()
                        .contentType("application/json")
                        .body(populator.getCandidate1())
                        .when()
                        .post("/candidates")
                        .then()
                        .statusCode(201)
                        .body("id", notNullValue())
                        .body("name", equalTo("Karl"))
                        .extract().path("id");


        //Testing getById
        given()
                .contentType("application/json")
                .when()
                .get("/candidates/"+id)
                .then()
                .statusCode(200)
                .body("candidate.educationBackground", equalTo("Programming c++ 1 year"));


    }



}
