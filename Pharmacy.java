package application;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.ArrayList;


public class Pharmacy {
    protected Label lblSelectedItems1 = new Label();
    protected Label lblSelectedItems2 = new Label();
    protected Label lblSelectedItems3 = new Label();
    protected Label lblSelectedItems4 = new Label();
    protected Label lblSelectedItems5 = new Label();
    protected Button del1 = new Button("X");
    protected Button del2 = new Button("X");
    protected Button del3 = new Button("X");
    protected Button del4 = new Button("X");
    protected Button del5 = new Button("X");
    private Text price = new Text("Payment :");
    protected int pay = 0 ;

    public VBox getPharmacy()
    {
    	VBox pharmPane = new VBox();
        del1.setVisible(false);
        del2.setVisible(false);
        del3.setVisible(false);
        del4.setVisible(false);
        del5.setVisible(false);

        ImageView  img1 = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/advil.jpg"));

        img1.setFitHeight(130);
        img1.setFitWidth(220);

        Label text1 = new Label("Advil 20mg Tablet");
        text1.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text1.setPadding(new Insets(2));
        Label text12 = new Label(" Nigh Pain");
        text12.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text12.setPadding(new Insets(2));
        Label text13 = new Label("$10");
        text13.setFont(Font.font("Times New Roman", FontWeight.BOLD, 22));
        text13.setPadding(new Insets(5,2,2,5));
        Label text14 = new Label("14% OFF");

        HBox T1314 = new HBox();
        T1314.setSpacing(2);
        T1314.getChildren().addAll(text13,text14);
        text14.setTextFill(Color.RED);
        text14.setPadding(new Insets(5,2,2,5));
        text14.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        Label text15 = new Label("MRP");
        text15.setTextFill(Color.LIGHTGRAY);
        Text text16 = new Text("$15.46");
        text16.setFill(Color.LIGHTGRAY);
        text15.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text16.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        HBox T1516 = new HBox();
        T1516.setSpacing(2);
        T1516.getChildren().addAll(text15,text16);
        text16.setStrikethrough(true);
        VBox box1  = new VBox(15);
        box1.setMaxHeight(350);
        box1.setMaxWidth(220);
        box1.setStyle("-fx-border-color:lightGray; -fx-border-width: 1px; -fx-border-radius: 8;");
        Button buy1 = new Button("Add to cart");
        box1.setBackground(new Background(new BackgroundFill(Color.rgb(255,255,255), CornerRadii.EMPTY, Insets.EMPTY)));
        box1.getChildren().addAll(img1,text1,text12,T1516,T1314,buy1);


        //adding to cart

        buy1.setOnAction( e -> {

           // shopMed1();
            lblSelectedItems1.setText("Advil 20mg Tablet \n $10");
            del1.setVisible(true);
            pay+=10 ;


        });

        DropShadow ds1 = new DropShadow();
        ds1.setOffsetY(4.0f);
        ds1.setOffsetX(4.0f);
        ds1.setColor(Color.GREY);

        box1.setEffect(ds1);


        ImageView   img2 = new ImageView(new  Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/cough.jpg"));
        img2.setFitHeight(150);
        img2.setFitWidth(220);
        Label text2 = new Label("Major 100mg Tablet");
        text2.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text2.setPadding(new Insets(2));
        Label text21 = new Label("Pain Reliever");
        text21.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text21.setPadding(new Insets(2));
        Label text22 = new Label("$20");
        text22.setFont(Font.font("Times New Roman", FontWeight.BOLD, 22));
        text22.setPadding(new Insets(5,2,2,5));
        Label text23 = new Label("14% OFF");
        text23.setTextFill(Color.RED);
        HBox T212 = new HBox();
        T212.setSpacing(2);
        T212.getChildren().addAll(text22,text23);
        text23.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text23.setPadding(new Insets(5,2,2,5));
        Label text25 = new Label("MRP");
        text25.setTextFill(Color.LIGHTGRAY);
        Text text26 = new Text("$22.46");
        text26.setFill(Color.LIGHTGRAY);
        text25.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text26.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        HBox T2516 = new HBox();
        T2516.setSpacing(2);
        T2516.getChildren().addAll(text25,text26);
        text26.setStrikethrough(true);
        VBox box2  = new VBox(10);
        box2.setMaxHeight(350);
        box2.setMaxWidth(220);
        box2.setStyle("-fx-border-color:lightGray; -fx-border-width: 1px; -fx-border-radius: 8;");
        box2.setBackground(new Background(new BackgroundFill(Color.rgb(255,255,255), CornerRadii.EMPTY, Insets.EMPTY)));
        Button buy2 = new Button("Add to cart");
        box2.getChildren().addAll(img2,text2,text21,T2516,T212,buy2);
        box2.setEffect(ds1);


        buy2.setOnAction( e -> {
            lblSelectedItems2.setText("Major 100mg Tablet \n $20");
            del2.setVisible(true);
            pay+=20;
        });



        ImageView   img3 = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/him.jpg"));
        img3.setFitHeight(150);
        img3.setFitWidth(200);
        Label text3 = new Label("Maitake 20mg Tablet");
        text3.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text3.setPadding(new Insets(2));
        Label text31 = new Label("Constipation Laxative");
        text31.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text31.setPadding(new Insets(2));
        Label text32 = new Label("$30");
        text32.setFont(Font.font("Times New Roman", FontWeight.BOLD, 22));
        text32.setPadding(new Insets(5,2,2,5));
        Label text33 = new Label("14% OFF");
        text33.setTextFill(Color.RED);
        text33.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text33.setPadding(new Insets(5,2,2,5));
        HBox T314 = new HBox();
        T314.getChildren().addAll(text32,text33);
        Label text35 = new Label("MRP");
        text35.setTextFill(Color.LIGHTGRAY);
        Text text36 = new Text("$45");
        text36.setFill(Color.LIGHTGRAY);
        text35.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text36.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        HBox T3516 = new HBox();
        T3516.setSpacing(2);
        T3516.getChildren().addAll(text35,text36);
        text36.setStrikethrough(true);
        VBox box3 = new VBox(10);
        box3.setMaxHeight(350);
        box3.setMaxWidth(120);
        box3.setStyle("-fx-border-color:lightGray; -fx-border-width: 1px; -fx-border-radius: 8;");
        box3.setBackground(new Background(new BackgroundFill(Color.rgb(255,255,255), CornerRadii.EMPTY, Insets.EMPTY)));
        Button buy3 = new Button("Add to cart");
        box3.getChildren().addAll(img3,text3,text31,T3516,T314,buy3);
        box3.setEffect(ds1);


        buy3.setOnAction(  e -> {
            lblSelectedItems3.setText("Maitake 20mg Tablet\n $30");
            del3.setVisible(true);
            pay+=30 ;
        });





        ImageView img4 = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/pain.jpg"));
        img4.setFitHeight(150);
        img4.setFitWidth(230);
        Label text4 = new Label("Covona 40mg Tablet");
        text4.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text4.setPadding(new Insets(2));
        Label text41 = new Label("Chesty Cough");
        text41.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text41.setPadding(new Insets(2));
        Label text42 = new Label("$40");
        text42.setFont(Font.font("Times New Roman", FontWeight.BOLD, 22));
        text42.setPadding(new Insets(5,2,2,5));
        Label text43 = new Label("14% OFF");
        text43.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text43.setPadding(new Insets(5,2,2,5));
        text43.setTextFill(Color.RED);
        HBox T444 = new HBox();
        T444.getChildren().addAll(text42,text43);
        Label text44 = new Label("MRP");
        text44.setTextFill(Color.LIGHTGRAY);
        text44.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        Text text45 = new Text("$12.46");
        text45.setFill(Color.LIGHTGRAY);
        text45.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        HBox T4516 = new HBox();
        T4516.setSpacing(2);
        T4516.getChildren().addAll(text44,text45);
        text45.setStrikethrough(true);
        VBox box4= new VBox(10);
        box4.setMaxHeight(350);
        box4.setMaxWidth(120);
        box4.setStyle("-fx-border-color:lightGray; -fx-border-width: 1px; -fx-border-radius: 8;");
        box4.setBackground(new Background(new BackgroundFill(Color.rgb(255,255,255), CornerRadii.EMPTY, Insets.EMPTY)));
        Button buy4 = new Button("Add to cart");
        box4.getChildren().addAll(img4,text4,text41,T4516,T444,buy4);
        box4.setEffect(ds1);



        buy4.setOnAction(  e -> {
            lblSelectedItems4.setText("Covona 40mg Tablet \n $40");
            del4.setVisible(true);
            pay+=40;

        });

        ImageView img5 = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/vapo.jpg"));
        img5.setFitHeight(150);
        img5.setFitWidth(220);
        Label text5 = new Label("VapoRub 5mg Tablet");
        text5.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text5.setPadding(new Insets(2));
        Label text51 = new Label("Fever Symptoms");
        text51.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text51.setPadding(new Insets(2));
        Label text52 = new Label("$40");
        text52.setFont(Font.font("Times New Roman", FontWeight.BOLD, 22));
        text52.setPadding(new Insets(5,2,2,5));
        Label text53 = new Label("14% OFF");
        text53.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text53.setPadding(new Insets(5,2,2,5));
        text53.setTextFill(Color.RED);
        HBox T515 = new HBox();
        T515.setSpacing(2);
        T515.getChildren().addAll(text52,text53);
        Label text55 = new Label("MRP");
        text55.setTextFill(Color.LIGHTGRAY);
        Text text56 = new Text("$54.46");
        text56.setFill(Color.LIGHTGRAY);
        text55.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        text56.setFont(Font.font("Times New Roman", FontWeight.BOLD, 16));
        HBox T5516 = new HBox();
        T5516.setSpacing(2);
        T5516.getChildren().addAll(text55,text56);
        text56.setStrikethrough(true);
        Button buy5 = new Button("Buy");
        VBox box5= new VBox(10);
        box5.setMaxHeight(350);
        box5.setMaxWidth(120);
        box5.setStyle("-fx-border-color:lightGray; -fx-border-width: 1px; -fx-border-radius: 8;");
        box5.setBackground(new Background(new BackgroundFill(Color.rgb(255,255,255), CornerRadii.EMPTY, Insets.EMPTY)));
        Button buy6 = new Button("Add to cart");
        box5.getChildren().addAll(img5,text5,text51,T5516,T515,buy6);
        box5.setId("zoom");
        box5.setEffect(ds1);


        buy6.setOnAction( e -> {
            lblSelectedItems5.setText("VapoRub 5mg Tablet \n $40");
            del5.setVisible(true);
            pay+=40 ;
        });


        Button yes = new Button("Show my Cart");
        yes.setStyle( "-fx-background-color: \nrgb(70,130,180)" +
                "; -fx-background-insets: 0,1,4,5,6;\n" +
                "    -fx-background-radius: 9,8,5,4,3;\n" +
                "    -fx-font-family: \"verdana\";\n" +
                "    -fx-font-size: 16px;\n" +
                "    -fx-font-weight: bold;\n" +
                "    -fx-text-fill: white;\n" +
                "    -fx-effect: dropshadow( three-pass-box , rgba(255,255,255,0.2) , 1, 0.0 , 0 , 1);");
        yes.setOnAction( e -> {
            BorderPane bp = new BorderPane();
            Text title = new Text("\n\t\t\tSHOPPING CART");
            title.setFill(Color.rgb(70,130,180));

            title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
            lblSelectedItems1.setFont(Font.font("Arial", FontWeight.BOLD, 18));
            lblSelectedItems2.setFont(Font.font("Arial", FontWeight.BOLD, 18));
            lblSelectedItems3.setFont(Font.font("Arial", FontWeight.BOLD, 18));
            lblSelectedItems4.setFont(Font.font("Arial", FontWeight.BOLD, 18));
            lblSelectedItems5.setFont(Font.font("Arial", FontWeight.BOLD, 18));



            del1.setStyle( "-fx-background-color: red");
            del2.setStyle( "-fx-background-color: red");
            del3.setStyle( "-fx-background-color: red");
            del4.setStyle( "-fx-background-color: red");
            del5.setStyle( "-fx-background-color: red");

            VBox pane = new VBox(40);
            pane.setSpacing(40);
            pane.setPadding(new Insets(20,20,20,10));
            bp.setCenter(pane);
            bp.setTop(title);

            HBox hbox1 = new HBox();
            hbox1.setSpacing(200);
            hbox1.getChildren().addAll(lblSelectedItems1,del1);


            HBox hbox2 = new HBox();
            hbox2.setSpacing(200);
            hbox2.getChildren().addAll(lblSelectedItems2,del2);


            HBox hbox3 = new HBox();
            hbox3.setSpacing(200);
            hbox3.getChildren().addAll(lblSelectedItems3,del3);


            HBox hbox4 = new HBox();
            hbox4.setSpacing(200);
            hbox4.getChildren().addAll(lblSelectedItems4,del4);

            HBox hbox5 = new HBox();
            hbox5.setSpacing(200);
            hbox5.getChildren().addAll(lblSelectedItems5,del5);


            del1.setOnAction(new EventHandler<ActionEvent>() {
                public void handle(ActionEvent e) {
                    lblSelectedItems1.setText("");
                    del1.setVisible(false);
                    //pay-=28 ;
                    price.setText("Total : " + Integer.toString(pay - 10 ));
                }
            });

            del2.setOnAction(new EventHandler<ActionEvent>() {
                public void handle(ActionEvent e) {
                    lblSelectedItems2.setText("");
                    del2.setVisible(false);
                 // pay-= 20 ;
                  price.setText("Total : " + Integer.toString(pay - 30 ));
                }
            });

            del3.setOnAction(new EventHandler<ActionEvent>() {
                public void handle(ActionEvent e) {
                    lblSelectedItems3.setText("");
                    del3.setVisible(false);
                    //pay-=20.5 ;
                  price.setText("Total : " + Integer.toString(pay - 60 ));
                }
            });

            del4.setOnAction(new EventHandler<ActionEvent>() {
                public void handle(ActionEvent e) {
                    lblSelectedItems4.setText("");
                    del4.setVisible(false);
                   // pay-=16 ;
                   price.setText("Total : " + Integer.toString(pay - 100 ));
                }
            });

            del5.setOnAction(new EventHandler<ActionEvent>() {
                public void handle(ActionEvent e) {
                    lblSelectedItems5.setText("");
                    del5.setVisible(false);
                    //pay-=34;
                  price.setText("Total : " + Integer.toString(pay - 140 ));

                }
            });

            
            price.setText("Total : " + Integer.toString(pay));
            price.setFont(Font.font("verdana", FontWeight.BOLD, 16));
            price.setFill(Color.rgb(70,130,180));

            pane.getChildren().addAll(hbox1,hbox2,hbox3,hbox4,hbox5,price);
            Stage stage = new Stage();
            stage.setScene( new Scene(bp, 500, 500));
            stage.show();
           
        });



        //first row
        HBox hbox = new HBox(25);

        box1.setPadding(new Insets(10));
        box2.setPadding(new Insets(10));
        box3.setPadding(new Insets(10));
        box4.setPadding(new Insets(10));
        box5.setPadding(new Insets(10));


        VBox cartBtn = new VBox(20);
        cartBtn.setPadding(new Insets(20,20,20,20));
        cartBtn.getChildren().add(yes);

        HBox hboxCart = new HBox();
        hboxCart.getChildren().add(cartBtn);
        hboxCart.setAlignment(Pos.TOP_RIGHT);

        hbox.getChildren().addAll(box1,box2,box3,box4,box5);

       
        pharmPane.getChildren().addAll(hboxCart,hbox);
        hbox.setAlignment(Pos.CENTER);
        
        //second row
        pharmPane.setOnMouseClicked(e->{
            HomePageClient hpc = new HomePageClient();

                Scene backhp = new Scene(hpc.buildClientHomePage(),1100,545);
                LoginPage.stage.setScene(backhp);
                backhp.getStylesheets().add(getClass().getResource("application.css").toExternalForm());



        });
        
        return pharmPane;

    }
  


}
