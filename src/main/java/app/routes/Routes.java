package app.routes;

import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.*;

public class Routes {

        CandidateRoutes candidateRoutes = new CandidateRoutes();
        ReportRoutes reportRoutes = new ReportRoutes();

    public EndpointGroup getRoutes(){
        return () -> {
            path("/candidates",candidateRoutes.getCandidateRoutes());
            path("/reports", reportRoutes.getReportRoutes());
        };
    }

}