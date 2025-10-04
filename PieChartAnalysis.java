package application;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.chart.*;
import javafx.scene.Group;
public class PieChartAnalysis  {

    public PieChart pieChartAnalysis() {
        ObservableList<PieChart.Data> pieChartData =
                FXCollections.observableArrayList(
                        new PieChart.Data("Attending Appointments", 60),
                        new PieChart.Data("Skiping Appointments", 25),
                        new PieChart.Data("Deleting Appointments", 15));
        final PieChart chart = new PieChart(pieChartData);
        chart.setTitle("Visits by speacility ");
        HomePageAdmin hpa = new HomePageAdmin();
        chart.setOnMouseClicked(e->{
            Scene backhp = new Scene(hpa.buildAdminHomePage(),1100,530);
            LoginPage.stage.setScene(backhp);
            backhp.getStylesheets().add(getClass().getResource("application.css").toExternalForm());


        });
        return chart;

    }

}