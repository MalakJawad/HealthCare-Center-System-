package application;
import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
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
public class LoginPage extends Application {
    public static Stage getStage() {
        return stage;
    }

    public static void setStage(Stage stage) {
        LoginPage.stage = stage;
    }

    protected static Stage stage;

    public static Scene getScene() {
        return scene;
    }

    public static void setScene(Scene scene) {
        LoginPage.scene = scene;
    }

    protected static Scene scene;

    private static final TextAlignment CENTER = null;
    String user1 = "zahraa_saja";
    String pw = "1234@1234";

    public static void main(String[] args) {
        launch(args);
    }


    @Override
    public void start(Stage stage) {
    this.stage=stage;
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
        Text comment1 = new Text();
        Text comment2 = new Text();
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
        lblUserName.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));
        lblPassword.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));

        gridPane.setAlignment(Pos.CENTER);
        lblUserName.setAlignment(Pos.BOTTOM_LEFT);
        txtUserName.setAlignment(Pos.BOTTOM_LEFT);
        lblPassword.setAlignment(Pos.BOTTOM_LEFT);
        pf.setAlignment(Pos.BOTTOM_LEFT);
        GridPane.setHalignment(btnLogin, HPos.RIGHT);


        //Adding Nodes to GridPane layout

        gridPane.add(lblUserName, 0, 0);
        gridPane.add(txtUserName, 0, 1);
        gridPane.add(comment1,0,2);
        gridPane.add(lblPassword, 0, 3);
        gridPane.add(pf, 0, 4);
        gridPane.add(comment2,0,5);
        gridPane.add(hbox, 0, 6);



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

        HomePage home =new HomePage();
        Scene newScene = new Scene(home.buildHome(),1000,530);
        btnLogin.setOnAction(e->{
            try {
                if (txtUserName.getText().equals("") && pf.getText().equals("")) {
                    lblUserName.setTextFill(Color.GREY);
                    comment1.setText("this field is required !");
                    comment1.setFill(Color.GREY);
                    txtUserName.setStyle("-fx-border-width: 1px; -fx-border-color: grey;");
                    lblPassword.setTextFill(Color.GREY);
                    comment2.setText("This field is required !");
                    comment2.setFill(Color.GREY);
                    pf.setStyle("-fx-border-width: 1px; -fx-border-color: grey;");

                } else if(txtUserName.getText().equals("") && pf.getText().equals(pw) ){
                    // empty username
                    lblUserName.setTextFill(Color.GREY);
                    comment1.setText("this field is required !");
                    comment1.setFill(Color.GREY);
                    txtUserName.setStyle("-fx-border-width: 1px; -fx-border-color: grey;");

                    // correct password
                    lblPassword.setTextFill(Color.GREEN);
                    comment2.setText("");
                    pf.setStyle("-fx-border-width: 1px; -fx-border-color: green;");

                }else if(txtUserName.getText().equals("") && !pf.getText().equals(pw) ){
                    // empty username
                    lblUserName.setTextFill(Color.GREY);
                    comment1.setText("this field is required !");
                    comment1.setFill(Color.GREY);
                    txtUserName.setStyle("-fx-border-width: 1px; -fx-border-color: grey;");
                    //wrong password
                    lblPassword.setTextFill(Color.RED);
                    comment2.setText("Wrong Password ");
                    comment2.setFill(Color.RED);
                    pf.setStyle("-fx-border-width: 1px; -fx-border-color: red;");
                    pf.setText("");
                } else if (!txtUserName.getText().equals(user1) && pf.getText().equals("")) {
                    lblUserName.setTextFill(Color.RED);
                    comment1.setText("Wrong Username ");
                    comment1.setFill(Color.RED);
                    txtUserName.setStyle("-fx-border-width: 1px; -fx-border-color: red;");
                    txtUserName.setText("");

                    // empty password
                    lblPassword.setTextFill(Color.GREY);
                    comment2.setText("This field is required !");
                    comment2.setFill(Color.GREY);
                    pf.setStyle("-fx-border-width: 1px; -fx-border-color: grey;");
                } else if (!txtUserName.getText().equals(user1) && !pf.getText().equals(pw)) {
                    lblUserName.setTextFill(Color.RED);
                    comment1.setText("Wrong Username ");
                    comment1.setFill(Color.RED);
                    txtUserName.setStyle("-fx-border-width: 1px; -fx-border-color: red;");
                    txtUserName.setText("");
                    ///
                    lblPassword.setTextFill(Color.RED);
                    comment2.setText("Wrong Password ");
                    comment2.setFill(Color.RED);
                    pf.setStyle("-fx-border-width: 1px; -fx-border-color: red;");
                    pf.setText("");
                }else if(txtUserName.getText().equals(user1) && pf.getText().equals("") ){
                    lblUserName.setTextFill(Color.GREEN);
                    txtUserName.setStyle("-fx-border-width: 1px; -fx-border-color: green;");
                    comment1.setText("");
                    lblPassword.setTextFill(Color.GREY);
                    comment2.setText("This field is required ! ");
                    comment2.setFill(Color.GREY);
                    pf.setStyle("-fx-border-width: 1px; -fx-border-color: grey;");
                }else if(txtUserName.getText().equals(user1) && !pf.getText().equals(pw) ){
                    lblUserName.setTextFill(Color.GREEN);
                    txtUserName.setStyle("-fx-border-width: 1px; -fx-border-color: green;");
                    lblPassword.setTextFill(Color.RED);
                    comment2.setText("Wrong Password ! ");
                    comment2.setFill(Color.RED);
                    pf.setStyle("-fx-border-width: 1px; -fx-border-color: red;");
                    pf.setText("");
                }else if(!txtUserName.getText().equals(user1) && pf.getText().equals(pf)){
                    //wrong
                    lblUserName.setTextFill(Color.RED);
                    comment1.setText("Wrong Username ");
                    comment1.setFill(Color.RED);
                    txtUserName.setStyle("-fx-border-width: 1px; -fx-border-color: red;");
                    txtUserName.setText("");
                    // verified password
                    lblPassword.setTextFill(Color.GREEN);
                    pf.setStyle("-fx-border-width: 1px; -fx-border-color: green;");
                } else if(txtUserName.getText().equals(user1) && pf.getText().equals(pw)  ) {
                    newScene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
                    getStage().setScene(newScene);
                }
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });


        //Adding BorderPane to the scene and loading CSS
        Scene scene = new Scene(hboxMain);
        scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("UCSF Health Medical Center");
        stage.setResizable(false);
        stage.show();
    }



}