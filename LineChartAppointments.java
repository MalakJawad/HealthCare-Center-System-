package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;
public class LineChartAppointments  {
    public LineChart getLine() {

        //defining the axes
        final NumberAxis xAxis = new NumberAxis();
        final NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("Number of Month");
        //creating the chart
        final LineChart<Number,Number> lineChart =
                new LineChart<Number,Number>(xAxis,yAxis);

        lineChart.setTitle("AppointmentS Per Month, 2022");
        //defining a series
        XYChart.Series series = new XYChart.Series();
        series.setName("Appointments Statistics");
        //populating the series with data
        series.getData().add(new XYChart.Data(1, 13));
        series.getData().add(new XYChart.Data(2, 34));
        series.getData().add(new XYChart.Data(3, 15));
        series.getData().add(new XYChart.Data(4, 14));
        series.getData().add(new XYChart.Data(5, 34));
        series.getData().add(new XYChart.Data(6, 36));
        series.getData().add(new XYChart.Data(7, 90));
        series.getData().add(new XYChart.Data(8, 45));
        series.getData().add(new XYChart.Data(9, 43));
        series.getData().add(new XYChart.Data(10, 27));
        series.getData().add(new XYChart.Data(11, 29));
        series.getData().add(new XYChart.Data(12, 75));


        lineChart.getData().add(series);
        HomePageAdmin hpa = new HomePageAdmin();
        lineChart.setOnMouseClicked(e->{
            Scene backhp = new Scene(hpa.buildAdminHomePage(),1100,530);
            LoginPage.stage.setScene(backhp);
            backhp.getStylesheets().add(getClass().getResource("application.css").toExternalForm());


        });
       return lineChart;
    }

}