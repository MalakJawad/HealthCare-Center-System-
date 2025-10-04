package application;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;


public class HomeSaja extends Application {


    public void start(Stage primaryStage) {
       
    	
    	  HBox pane = new HBox(10);
          pane.setPadding(new Insets(5, 5, 5, 5));
          BorderPane borderpane = new BorderPane();
    	
    	 borderpane.setTop(pane);
    	 
    	 
        Circle circle1 = new Circle(120,100,100,Color.BLACK);
        circle1.setStroke(Color.WHITE);
        circle1.setStrokeWidth(4);
        Image map1 = new Image("C:\\Users\\Dell\\Desktop/doctor.png");
        ImagePattern pattern1 = new ImagePattern(map1);
        circle1.setFill(pattern1);
       
    

        Circle circle2 = new Circle(420,100,100,Color.RED);
        circle2.setStroke(Color.WHITE);
        circle2.setStrokeWidth(4);
        Image map2 = new Image("C:\\\\Users\\\\Dell\\\\Desktop/medcine.png");
        ImagePattern pattern2 = new ImagePattern(map2);
        circle2.setFill(pattern2);
        
        
        Circle circle3 = new Circle(120,400,100,Color.BLACK);
        Image map3 = new Image("C:\\\\Users\\\\Dell\\\\Desktop/needle.png");
        ImagePattern pattern3 = new ImagePattern(map3);
        circle3.setFill(pattern3);
        
        
        Circle circle4 = new Circle(420,400,100,Color.BLACK);
        circle4.setFill(null);
        Image map4 = new Image("C:\\\\Users\\\\Dell\\\\Desktop/calender.png");
        ImagePattern pattern4 = new ImagePattern(map4);
        circle4.setFill(pattern4);
        circle4.setStroke(Color.WHITE);
        circle4.setStrokeWidth(4);
        
        
        Group root = new Group();
        root.getChildren().addAll(circle1,circle2,circle3,circle4);
       
        
        borderpane.setCenter(root);
        Scene scene = new Scene(borderpane);
        scene.setFill(Color.web("D3d3d3"));
        
        
        
        scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
        primaryStage.setScene(scene);
      
        primaryStage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }
}