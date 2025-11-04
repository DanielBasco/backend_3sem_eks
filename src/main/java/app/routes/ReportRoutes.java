package app.routes;

import app.controllers.ReportController;
import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.get;

public class ReportRoutes {

    ReportController reportController = new ReportController();


    public EndpointGroup getReportRoutes(){
        return () -> {
            get("/candidates/top-by-popularity", ctx -> reportController.getTopTalent(ctx));
        };
    }
}
