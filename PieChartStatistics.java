package application;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.chart.*;
import javafx.scene.Group;
public class PieChartStatistics  {

        public PieChart pieChart() {
        ObservableList<PieChart.Data> pieChartData =
                FXCollections.observableArrayList(
                        new PieChart.Data("Internal Medicine", 13),
                        new PieChart.Data("Physiotherapy", 15),
                        new PieChart.Data("Ear Nose Throat diseases", 10),
                        new PieChart.Data("Neurology", 10),
                        new PieChart.Data("Cardioligist", 20),
                        new PieChart.Data("dermatoligist", 15),
                        new PieChart.Data("Radiologist", 8),
                        new PieChart.Data("Densit", 15));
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