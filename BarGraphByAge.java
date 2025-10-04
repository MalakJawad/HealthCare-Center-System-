package application;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;
public class BarGraphByAge  {
    final static String week1 = "week1";
    final static String week2 = "week2";
    final static String week3 = "week3";
    final static String week4 = "week4";

     public BarChart getBarGraph() {

        final CategoryAxis xAxis = new CategoryAxis();
        final NumberAxis yAxis = new NumberAxis();
        final BarChart<String,Number> bc =
                new BarChart<>(xAxis,yAxis);
        bc.setTitle("Last month Visits Summary");
        xAxis.setLabel("Country");
        yAxis.setLabel("Value");
        XYChart.Series series1 = new XYChart.Series();
        series1.setName("toddleres");
        series1.getData().add(new XYChart.Data(week1,450));
        series1.getData().add(new XYChart.Data(week2, 678));
        series1.getData().add(new XYChart.Data(week3, 234));
        series1.getData().add(new XYChart.Data(week4, 906));


        XYChart.Series series2 = new XYChart.Series();
        series2.setName("teenagers");
        series2.getData().add(new XYChart.Data(week1, 1054));
        series2.getData().add(new XYChart.Data(week2, 358));
        series2.getData().add(new XYChart.Data(week3, 208));
        series2.getData().add(new XYChart.Data(week4, 609));


        XYChart.Series series3 = new XYChart.Series();
        series3.setName("adults");
        series3.getData().add(new XYChart.Data(week1, 457));
        series3.getData().add(new XYChart.Data(week2, 482));
        series3.getData().add(new XYChart.Data(week3, 180));
        series3.getData().add(new XYChart.Data(week4, 1750));

        XYChart.Series series4 = new XYChart.Series();
        series3.setName("senior citizens");
        series3.getData().add(new XYChart.Data(week1, 457));
        series3.getData().add(new XYChart.Data(week2, 482));
        series3.getData().add(new XYChart.Data(week3, 180));
        series3.getData().add(new XYChart.Data(week4, 1750));

        bc.getData().addAll(series1, series2, series3,series4);
        HomePageAdmin hpa = new HomePageAdmin();
        bc.setOnMouseClicked(e->{
           Scene backhp = new Scene(hpa.buildAdminHomePage(),1100,530);
           LoginPage.stage.setScene(backhp);
           backhp.getStylesheets().add(getClass().getResource("application.css").toExternalForm());


        });
        return bc;
    }

}