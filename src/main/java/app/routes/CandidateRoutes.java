package app.routes;

import app.controllers.CandidateController;
import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.*;

public class CandidateRoutes {

     CandidateController candidateController = new CandidateController();

     public EndpointGroup getCandidateRoutes(){
         return () -> {
             post("", ctx -> candidateController.create(ctx));
             put("/{id}", ctx -> candidateController.update(ctx));
             get("", ctx -> candidateController.getAll(ctx));
             get("/{id}", ctx -> candidateController.getById(ctx));
             delete("/{id}", ctx -> candidateController.delete(ctx));
             put("/{candidateId}/skills/{skillId}", ctx -> candidateController.addSkillToCandidate(ctx));

         };
     }
}
