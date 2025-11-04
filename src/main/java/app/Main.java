package app;

import app.config.ApplicationConfig;
import app.dtos.ListDataDTO;
import app.services.ApiServices;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationConfig.startServer(7007);

        /*
        ApiServices apiServices = new ApiServices();

        try {

            ListDataDTO data = apiServices.fetchDataFromAPI();
            System.out.println(data);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to fetch data");
        } */


    }
}