package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
public class HomePage {


    public VBox buildHome(){
         BorderPane bp = new BorderPane();
         bp.setPadding(new Insets(10,10,10,10));
         HBox hboxTabs = new HBox();
       
         hboxTabs.setPadding(new Insets(10,10,10,10));
         hboxTabs.setAlignment(Pos.CENTER);

         Rectangle rectangle1 = new Rectangle(220,90);
         Rectangle rectangle2 = new Rectangle(220,90);
         Rectangle rectangle3 = new Rectangle(220,90);
         Rectangle rectangle4 = new Rectangle(220,90);
         rectangle1.setFill(Color.WHITE);
         rectangle2.setFill(Color.WHITE);
         rectangle3.setFill(Color.WHITE);
         rectangle4.setFill(Color.WHITE);
         rectangle1.setArcWidth(15);
         rectangle1.setArcHeight(25);
         rectangle2.setArcWidth(15);
         rectangle2.setArcHeight(25);
         rectangle3.setArcWidth(15);
         rectangle3.setArcHeight(25);
        rectangle4.setArcWidth(15);
        rectangle4.setArcHeight(25);
         //rectangle 1 content
         HBox hboxrec1 = new HBox();
         hboxrec1.setSpacing(10);
         VBox vboxrec1 = new VBox();
         vboxrec1.setSpacing(5);
         ImageView img1 = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/patient.png"));
         img1.setFitHeight(60);
         img1.setFitWidth(50);
         Text text1 = new Text("\nClient");
         Text text2 = new Text("register and appointment ");
         Button text3 = new Button("click here");
         text3.setTextFill(Color.WHITE);
         text3.setPadding(new Insets(10));
         text3.setId("buttonClick1");
        HomePageClient hpClient = new HomePageClient();
        Scene newwScene = new Scene(hpClient.buildClientHomePage(),1100,545);
        text3.setOnAction(e->{
            LoginPage.stage.setScene(newwScene);
            newwScene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

         });

         text1.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
         text2.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
         text3.setFont(Font.font("Verdana", FontWeight.NORMAL, 12));
         text3.setOnMouseClicked(e->{
         text3.setFont(Font.font("Verdana", FontWeight.NORMAL, 11));
         });
          
         text1.setId("texts");
         text2.setId("texts");
       
         vboxrec1.getChildren().addAll(text1,text2,text3);

         hboxrec1.getChildren().addAll(img1,vboxrec1);
         hboxrec1.setAlignment(Pos.CENTER);
         //rectangle 2 content
         HBox hboxrec2 = new HBox();
         hboxrec2.setSpacing(10);
         VBox vboxrec2 = new VBox();
         vboxrec2.setSpacing(5);
         ImageView img2 = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/download.png"));
         img2.setFitHeight(60);
         img2.setFitWidth(50);
         Text text12 = new Text("\nAdmin");
         Text text22 = new Text("contact and updates");
        Button text32 = new Button("click here");
         text12.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
         text22.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
         text32.setFont(Font.font("Verdana", FontWeight.NORMAL, 11));
        HomePageAdmin admin = new HomePageAdmin();
        Scene newwScene6 = new Scene(admin.buildAdminHomePage(),1100,530);
        text32.setOnAction(e->{
        	System.out.println("hi");
            LoginPage.stage.setScene(newwScene6);
            newwScene6.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

        });

         text32.setTextFill(Color.WHITE);
         text32.setPadding(new Insets(10));
         text32.setId("buttonClick2");
         text12.setId("texts");
         text22.setId("texts");
         
         vboxrec2.getChildren().addAll(text12,text22,text32);
         hboxrec2.getChildren().addAll(img2,vboxrec2);
         hboxrec2.setAlignment(Pos.CENTER);

         //rectangle 3 content
         HBox hboxrec3 = new HBox();
         hboxrec3.setSpacing(10);
         VBox vboxrec3 = new VBox();
         vboxrec3.setSpacing(5);
         ImageView img3 = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/money2.png"));
         img3.setFitHeight(60);
         img3.setFitWidth(60);
         Text text13 = new Text("\nCheckOut");
         Text text23 = new Text("pay by creditCard ");
         Button text33 = new Button("click here");
         text13.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
         text23.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
         text33.setFont(Font.font("Verdana", FontWeight.NORMAL, 11));
         
        MedicalCenterRates checkout = new MedicalCenterRates();
            Scene newwScene3 = new Scene(checkout.getCheckout(),1000,700);
        text33.setOnAction(e->{
            LoginPage.stage.setScene(newwScene3);
            newwScene3.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

        });
         text13.setId("texts");
         text23.setId("texts");
         text33.setTextFill(Color.WHITE);
         text33.setPadding(new Insets(10));
         text33.setId("buttonClick3");
         vboxrec3.getChildren().addAll(text13,text23,text33);
         hboxrec3.getChildren().addAll(img3,vboxrec3);
         hboxrec3.setAlignment(Pos.CENTER);
        //rectangle 4 content
        HBox hboxrec4 = new HBox();
        hboxrec4.setSpacing(10);
        VBox vboxrec4 = new VBox();
        vboxrec4.setSpacing(5);
        ImageView img4 = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/sql.png"));
        img4.setFitHeight(60);
        img4.setFitWidth(50);
        Text text14 = new Text("\nDataBase");
        Text text24 = new Text("database tables");
        Button textbt34 = new Button("click here");
        text14.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        text24.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
        textbt34.setFont(Font.font("Verdana", FontWeight.NORMAL, 11));
        textbt34.setOnAction(e->{
        	 RetrieveDataAdd databaseAppointment = new RetrieveDataAdd();
             Scene newwScene7 = new Scene(databaseAppointment.retrieveAdd(),1400,750);
             LoginPage.stage.setScene(newwScene7);
             newwScene7.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
        });
      

        
        text14.setId("texts");
        text24.setId("texts");
        textbt34.setTextFill(Color.WHITE);
        textbt34.setPadding(new Insets(10));
        textbt34.setId("buttonClick4");
        vboxrec4.getChildren().addAll(text14,text24,textbt34);
        hboxrec4.getChildren().addAll(img4,vboxrec4);
        hboxrec4.setAlignment(Pos.CENTER);
         //
         HBox hboxTabsContent = new HBox();
         hboxTabsContent.setSpacing(60);
         hboxTabsContent.setPadding(new Insets(10,10,10,12));
         hboxTabsContent.setAlignment(Pos.CENTER);
         
         StackPane rec1 = new StackPane();
         rec1.getChildren().addAll(rectangle1,hboxrec1);
         StackPane rec2 = new StackPane();
         rec2.getChildren().addAll(rectangle2,hboxrec2);
         StackPane rec3 = new StackPane();
         rec3.getChildren().addAll(rectangle3,hboxrec3);
         StackPane rec4 = new StackPane();
         rec4.getChildren().addAll(rectangle4,hboxrec4);
         hboxTabs.setSpacing(30);
         hboxTabs.getChildren().addAll(rec1,rec2,rec3,rec4);

         StackPane pane = new StackPane();
         pane.getChildren().addAll(hboxTabs);

         ImageView imgMain = new ImageView(new Image("C:\\\\Users\\\\Dell\\\\Desktop\\\\imagesProgramming/med2.jpg"));
         imgMain.setFitWidth(1000);
       
         bp.setId("bp2");
         bp.setBottom(pane);
         VBox main = new VBox();

         main.getChildren().addAll(imgMain,bp);
         main.setAlignment(Pos.CENTER);

         return main;
     }
}
