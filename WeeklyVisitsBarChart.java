package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;
public class WeeklyVisitsBarChart extends Application {
    final static String week1 = "week1";
    final static String week2 = "week2";
    final static String week3 = "week3";
    final static String week4 = "week4";

    @Override public void start(Stage stage) {
        stage.setTitle("Bar Chart Sample");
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
        series2.setName("adults");
        series2.getData().add(new XYChart.Data(week1, 1054));
        series2.getData().add(new XYChart.Data(week2, 358));
        series2.getData().add(new XYChart.Data(week3, 208));
        series2.getData().add(new XYChart.Data(week4, 609));


        XYChart.Series series3 = new XYChart.Series();
        series3.setName("senior citizenship");
        series3.getData().add(new XYChart.Data(week1, 457));
        series3.getData().add(new XYChart.Data(week2, 482));
        series3.getData().add(new XYChart.Data(week3, 180));
        series3.getData().add(new XYChart.Data(week4, 1750));

        Scene scene = new Scene(bc,800,600);
        bc.getData().addAll(series1, series2, series3);
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}