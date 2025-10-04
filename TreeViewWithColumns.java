package application;

import java.util.Arrays;
import java.util.List;
import javafx.application.Application;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.TreeTableColumn;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeTableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
public class TreeViewWithColumns extends Application {
 List<Doctor> Doctors = Arrays.<Doctor>asList(
		 new Doctor("Ethan Williams", "ethan.williams@example.com","Monday 12:30pm till 17:45pm"),
		 new Doctor("Emma Jones", "emma.jones@example.com","Monday 12:30pm till 17:45pm"),
		 new Doctor("Michael Brown", "michael.brown@example.com","Monday 12:30pm till 17:45pm"),
		 new Doctor("Anna Black", "anna.black@example.com","Monday 12:30pm till 17:45pm"),
		 new Doctor("Rodger York", "roger.york@example.com","Monday 12:30pm till 17:45pm"),
		 new Doctor("Susan Collins", "susan.collins@example.com","Monday 12:30pm till 17:45pm"));
	
		 
		 final TreeItem<Doctor> root = 
		 new TreeItem<>(
				 new Doctor("Internal Medicine", "Emails","Avialability")
				
				 );
	     
		
			     
		 public static void main(String[] args) {
		 Application.launch(TreeViewWithColumns.class, args);
		 }
		 @Override
		 public void start(Stage stage) {
		 root.setExpanded(true);
		
		 Doctors.stream().forEach((Doctor) -> {
		 root.getChildren().add(new TreeItem<>(Doctor));
		 });
		
		 stage.setTitle("Tree Table View Sample");
		 final Scene scene = new Scene(new Group(), 600, 600);
		 scene.setFill(Color.LIGHTGRAY);
		 Group sceneRoot = (Group) scene.getRoot();
		 TreeTableColumn<Doctor, String> doctorColumn = 
		 new TreeTableColumn<>("Doctor");
		 doctorColumn.setPrefWidth(150);
		 doctorColumn.setCellValueFactory(
		 (TreeTableColumn.CellDataFeatures<Doctor, String> param) -> 
		 new ReadOnlyStringWrapper(param.getValue().getValue().getName())
		 );
		 TreeTableColumn<Doctor, String> emailColumn = 
		 new TreeTableColumn<>("Email");
		 emailColumn.setPrefWidth(190);
		 emailColumn.setCellValueFactory(
		 (TreeTableColumn.CellDataFeatures<Doctor, String> param) -> 
		 new ReadOnlyStringWrapper(param.getValue().getValue().getEmail())
		 );
		 TreeTableColumn<Doctor, String> timeColumn = 
				 new TreeTableColumn<>("Time");
		 timeColumn.setPrefWidth(190);
		 timeColumn.setCellValueFactory(
		(TreeTableColumn.CellDataFeatures<Doctor, String> param) -> 
				 new ReadOnlyStringWrapper(param.getValue().getValue().getTime())
				 );
		 TreeTableView<Doctor> treeTableView = new TreeTableView<>(root);
		 treeTableView.getColumns().setAll(doctorColumn, emailColumn,timeColumn);
		
		 sceneRoot.getChildren().addAll(treeTableView);
		 
		 stage.setScene(scene);
		 stage.show();
		 }
		 public class Doctor {
		 private SimpleStringProperty name;
		 private SimpleStringProperty email;
		 private SimpleStringProperty time;
		 public SimpleStringProperty nameProperty() {
		 if (name == null) {
		 name = new SimpleStringProperty(this, "name");
		 }
		 return name;
		 }
		 public SimpleStringProperty emailProperty() {
		 if (email == null) {
		 email = new SimpleStringProperty(this, "email");
		 }
		 return email;
		 }
		 public SimpleStringProperty timeProperty() {
			 if (time == null) {
			 time = new SimpleStringProperty(this, "time");
			 }
			 return time;
			 }
		 private Doctor(String name, String email, String time) {
		 this.name = new SimpleStringProperty(name);
		 this.email = new SimpleStringProperty(email);
		 this.time = new SimpleStringProperty(time);
		 }
		 public String getName() {
		 return name.get();
		 }
		 public void setName(String fName) {
		 name.set(fName);
		 }
		 public String getEmail() {
		 return email.get();
		 }
		 public void setEmail(String fName) {
		 email.set(fName);
		 }
		 public String getTime() {
			 return time.get();
			 }
			 public void setTime(String fName) {
			 time.set(fName);
			 }
		 }
		}