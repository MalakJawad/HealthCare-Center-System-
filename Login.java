package application;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Reflection;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
public class Login extends Application {
 
 private static final TextAlignment CENTER = null;
String user = "zahraa_saja";
 String pw = "password1234";
 String checkUser, checkPw;
 
    public static void main(String[] args) {
        launch(args);
    }
     
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Login Page");
        
        BorderPane bp = new BorderPane();
        bp.setPadding(new Insets(10,50,50,50));
        
        //Adding HBox
        HBox hb = new HBox();
        hb.setPadding(new Insets(20,20,20,30));
 
        //Adding image view
        ImageView image = new ImageView(new Image("C:\\Users\\Dell\\Desktop/UCSF.jpg"));
        image.setFitHeight(300);
        image.setFitWidth(400);
        //Adding GridPane
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(20,20,20,20));
        gridPane.setHgap(5);
        gridPane.setVgap(5);
        
       //Implementing Nodes for GridPane
        Label lblUserName = new Label("Username");
        final TextField txtUserName = new TextField();
        Label lblPassword = new Label("Password");
        final PasswordField pf = new PasswordField();
        Button btnLogin = new Button("Login");
        btnLogin.setPrefWidth(120);
        Button btnSignUp = new Button("SignUp");
        btnSignUp.setPrefWidth(120);
        HBox hbox = new HBox();
        hbox.setPadding(new Insets(10));
        hbox.setSpacing(10);
        hbox.setAlignment(Pos.CENTER);
        hbox.getChildren().addAll(btnSignUp,btnLogin);
        final Label lblMessage = new Label("");
        lblUserName.setTextFill(Color.DEEPSKYBLUE);
        lblPassword.setTextFill(Color.DEEPSKYBLUE);
        btnLogin.setTextFill(Color.WHITE);
        btnSignUp.setTextFill(Color.WHITE);
        lblUserName.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblPassword.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        
        gridPane.setAlignment(Pos.CENTER);
        lblUserName.setAlignment(Pos.BOTTOM_LEFT);
        txtUserName.setAlignment(Pos.BOTTOM_LEFT);
        lblPassword.setAlignment(Pos.BOTTOM_LEFT);
        pf.setAlignment(Pos.BOTTOM_LEFT);
  	    GridPane.setHalignment(btnLogin, HPos.RIGHT);
  	    
        //Adding Nodes to GridPane layout
  	    
        gridPane.add(lblUserName, 0, 0);
        gridPane.add(txtUserName, 0, 1);
        gridPane.add(lblPassword, 0, 2);
        gridPane.add(pf, 0, 3);
        gridPane.add(hbox, 0, 4);
       
        
                
        //Reflection for gridPane
        //Reflection r = new Reflection();
        //r.setFraction(0.2f);
        //gridPane.setEffect(r);
        
        //DropShadow effect 
        //DropShadow dropShadow = new DropShadow();
       // dropShadow.setOffsetX(1);
        //dropShadow.setOffsetY(1);
        
        //Adding text and DropShadow effect to it
        Text text = new Text("Olive View-Ocala");
        Text text1 = new Text("");
        text1.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        text.setFont(Font.font("Verdana", FontWeight.BOLD, 28));
        
       // text.setEffect(dropShadow);
        
        //Adding text to HBox
   
        
                          
        //Add ID's to Nodes
        bp.setId("backgroundcolor");
        btnLogin.setId("btnLogin");
        btnSignUp.setId("btnSignUp");
        text.setId("text");
        text1.setId("text1");  
        text1.setTextAlignment(CENTER);
      
        //Circles for btnLogin
        Circle circle1 = new Circle(20);
        circle1.setStroke(Color.WHITE);
        circle1.setStrokeWidth(4);
        Image map1 = new Image("C:\\Users\\Dell\\Desktop/insta.png");
        ImagePattern pattern1 = new ImagePattern(map1);
        circle1.setFill(pattern1);
       
    

        Circle circle2 = new Circle(20);
        circle2.setStroke(Color.WHITE);
        circle2.setStrokeWidth(4);
        Image map2 = new Image("C:\\\\Users\\\\Dell\\\\Desktop/twitter.png");
        ImagePattern pattern2 = new ImagePattern(map2);
        circle2.setFill(pattern2);
        
        
        Circle circle3 = new Circle(20);
        Image map3 = new Image("C:\\\\Users\\\\Dell\\\\Desktop/wp.png");
        ImagePattern pattern3 = new ImagePattern(map3);
        circle3.setFill(pattern3);
        
        
        Circle circle4 = new Circle(20);
        circle4.setFill(null);
        Image map4 = new Image("C:\\\\Users\\\\Dell\\\\Desktop/fb.png");
        ImagePattern pattern4 = new ImagePattern(map4);
        circle4.setFill(pattern4);
        circle4.setStroke(Color.WHITE);
        circle4.setStrokeWidth(4);
        
        
        HBox root = new HBox();
        root.setAlignment(Pos.CENTER);
        root.setSpacing(10);
        root.getChildren().addAll(circle1,circle2,circle3,circle4);
        
        
        //Add HBox and GridPane layout to BorderPane Layout
        VBox vb = new VBox();
        vb.setAlignment(Pos.CENTER);
        vb.getChildren().addAll(image,gridPane);
        
        bp.setCenter(vb);  
        bp.setBottom(root);
        //Adding Image 
        ImageView imageMain = new ImageView("C:\\Users\\Dell\\Desktop/maps.jpg");
        imageMain.setFitWidth(800);
        imageMain.setFitHeight(700);
        
        HBox hboxMain = new HBox();
        hbox.setAlignment(Pos.CENTER);
        hboxMain.getChildren().addAll(imageMain,bp);
        //Adding BorderPane to the scene and loading CSS
     Scene scene = new Scene(hboxMain);
     scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
     primaryStage.setScene(scene);
       primaryStage.titleProperty().bind(
                 scene.widthProperty().asString().
                 concat(" : ").
                 concat(scene.heightProperty().asString()));
     primaryStage.setResizable(false);
     primaryStage.show();
    }
}