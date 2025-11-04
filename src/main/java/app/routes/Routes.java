package app.routes;

import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.*;

public class Routes {

        CandidateRoutes candidateRoutes = new CandidateRoutes();

    public EndpointGroup getRoutes(){
        return () -> {
            path("/candidates",candidateRoutes.getCandidateRoutes());
            //Lav din egne paths
            //path("/poem", poemRoutes.getRoutes());
        };
    }

}