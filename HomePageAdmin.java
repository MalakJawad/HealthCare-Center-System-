package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class HomePageAdmin  {

    public VBox buildAdminHomePage(){

        BorderPane bp = new BorderPane();
        bp.setPadding(new Insets(10,10,10,10));
        HBox hboxTabs = new HBox();

        hboxTabs.setSpacing(5);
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
        ImageView img1 = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/contact.png"));
        img1.setFitHeight(70);
        img1.setFitWidth(60);
        Text text1 = new Text("\nContact");
        Text text2 = new Text("Between Employees");
        Button text3 = new Button("Click Here");
        ContactEmployeePage contact = new ContactEmployeePage();
        Scene newScene = new Scene(contact.getContact(),800,600);
        text3.setOnAction(e->{
            LoginPage.stage.setScene(newScene);
            newScene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

        });
        text1.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        text2.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
        text3.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
        text3.setOnMouseClicked(e->{
            text3.setFont(Font.font("Verdana", FontWeight.NORMAL, 12));
        });

        text1.setId("texts");
        text2.setId("texts");
        text3.setTextFill(Color.WHITE);
        text3.setPadding(new Insets(10));
        text3.setId("buttonClick1");
        vboxrec1.getChildren().addAll(text1,text2,text3);

        hboxrec1.getChildren().addAll(img1,vboxrec1);
        hboxrec1.setAlignment(Pos.CENTER);
        //rectangle 2 content
        HBox hboxrec2 = new HBox();
        hboxrec2.setSpacing(10);
        VBox vboxrec2 = new VBox();
        vboxrec2.setSpacing(5);
        ImageView img2 = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/pieChart.png"));
        img2.setFitHeight(50);
        img2.setFitWidth(50);
        Text text12 = new Text("\nVisited Specialties");
        Text text22 = new Text("Pie Chart Per Year");
        Button text32 = new Button("Click Here");
        text12.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        text22.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
        text32.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
        PieChartStatistics pie = new PieChartStatistics();
        Scene newScene2 = new Scene(pie.pieChart(),800,600);
        text32.setOnAction(e->{
            LoginPage.stage.setScene(newScene2);

        });

        text12.setId("texts");
        text22.setId("texts");
        text32.setTextFill(Color.WHITE);
        text32.setPadding(new Insets(10));
        text32.setId("buttonClick2");
        vboxrec2.getChildren().addAll(text12,text22,text32);
        hboxrec2.getChildren().addAll(img2,vboxrec2);
        hboxrec2.setAlignment(Pos.CENTER);

        //rectangle 3 content
        HBox hboxrec3 = new HBox();
        hboxrec3.setSpacing(10);
        VBox vboxrec3 = new VBox();
        vboxrec3.setSpacing(5);
        ImageView img3 = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/BarGraph.png"));
        img3.setFitHeight(60);
        img3.setFitWidth(70);
        Text text13 = new Text("\nVisited Ages");
        Text text23 = new Text("Bar Graph Per Year");
        Button text33 = new Button("Click Here");
        text13.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        text23.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
        text33.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
        BarGraphByAge barGraph = new BarGraphByAge();
        Scene newScene6 = new Scene(barGraph.getBarGraph(),800,600);
        text33.setOnAction(e->{
            LoginPage.stage.setScene(newScene6);

        });
        text13.setId("texts");
        text23.setId("texts");
        text33.setTextFill(Color.WHITE);
        text33.setPadding(new Insets(10));
        text33.setId("buttonClick3");
        vboxrec3.getChildren().addAll(text13,text23,text33);
        hboxrec3.getChildren().addAll(img3,vboxrec3);
        hboxrec3.setAlignment(Pos.CENTER);
        //Rectangle 4 content
        HBox hboxrec4 = new HBox();
        hboxrec4.setSpacing(10);
        VBox vboxrec4 = new VBox();
        vboxrec4.setSpacing(5);
        ImageView img4 = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/lineChart.png"));
        img4.setFitHeight(70);
        img4.setFitWidth(80);
        Text text14 = new Text("\nAppointments");
        Text text24 = new Text("line Chart ");
        Button text34 = new Button("Click Here");
        LineChartAppointments line = new LineChartAppointments();
        Scene newScene5 = new Scene(line.getLine(),800,600);
        text34.setOnAction(e->{
            LoginPage.stage.setScene(newScene5);
        });
        text14.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        text24.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
        text34.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
        
        text34.setOnMouseClicked(e->{
            text34.setFont(Font.font("Verdana", FontWeight.NORMAL, 12));
        });
        text14.setId("texts");
        text24.setId("texts");
        text34.setTextFill(Color.WHITE);
        text34.setPadding(new Insets(10));
        text34.setId("buttonClick4");
        vboxrec4.getChildren().addAll(text14,text24,text34);
        hboxrec4.getChildren().addAll(img4,vboxrec4);
        hboxrec4.setAlignment(Pos.CENTER);
        //
        HBox hboxTabsContent = new HBox();
        hboxTabsContent.setSpacing(40);
        hboxTabsContent.setPadding(new Insets(20));
        hboxTabsContent.setAlignment(Pos.CENTER);

        StackPane pane1 = new StackPane();
        pane1.getChildren().addAll(rectangle1,hboxrec1);
        StackPane pane2 = new StackPane();
        pane2.getChildren().addAll(rectangle2,hboxrec2);
        StackPane pane3 = new StackPane();
        pane3.getChildren().addAll(rectangle3,hboxrec3);
        StackPane pane4 = new StackPane();
        pane4.getChildren().addAll(rectangle4,hboxrec4);
        hboxTabsContent.getChildren().addAll(pane1,pane2,pane3,pane4);


        ImageView imgMain = new ImageView(new Image("C:\\\\Users\\\\Dell\\\\Desktop\\\\imagesProgramming/med2.jpg"));
        imgMain.setFitWidth(1100);
        bp.setId("bp2");
        bp.setBottom(hboxTabsContent);
        VBox main = new VBox();
        main.getChildren().addAll(imgMain,bp);
        main.setAlignment(Pos.CENTER);
        //Scene scene = new Scene(main,1100,545);
        HomePage hp = new HomePage();
        main.setOnMouseClicked(e->{
                Scene backhp = new Scene(hp.buildHome(),1000,545);
                LoginPage.stage.setScene(backhp);
                backhp.getStylesheets().add(getClass().getResource("application.css").toExternalForm());


        });
        return main;


    }


}
