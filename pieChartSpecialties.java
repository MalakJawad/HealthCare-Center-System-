package application;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.chart.*;
import javafx.scene.Group;
public class pieChartSpecialties extends Application {
 @Override public void start(Stage stage) {
 Scene scene = new Scene(new Group());
 stage.setTitle("Group Ages Visits Throughout the year ");
 stage.setWidth(500);
 stage.setHeight(500);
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
 
 ((Group) scene.getRoot()).getChildren().add(chart);
 stage.setScene(scene);
 stage.setTitle("Pie Chart for the most visited specialties");
 stage.show();
 }
 public static void main(String[] args) {
 launch(args);
 }
}