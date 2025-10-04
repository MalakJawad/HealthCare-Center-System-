package application;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Callback;
public class RetrieveDataAdd  {
   


    final HBox hb = new HBox();
    public VBox retrieveAdd() {
    	 VBox main = new VBox(60);
    	  final HBox hbox = new HBox();
        //HBox
        HBox hboxTabs = new HBox(60);
        hboxTabs.setSpacing(5);
        hboxTabs.setPadding(new Insets(10,10,10,10));
        hboxTabs.setAlignment(Pos.CENTER);

        //Create rectagles with arc and width
        Rectangle rectangle1 = new Rectangle(220,90);
        Rectangle rectangle2 = new Rectangle(220,90);
        Rectangle rectangle3 = new Rectangle(220,90);
        Rectangle rectangle4 = new Rectangle(220,90);

        rectangle1.setFill(Color.ORANGE);
        rectangle2.setFill(Color.SLATEBLUE);
        rectangle3.setFill(Color.GOLD);
        rectangle4.setFill(Color.FORESTGREEN);

        rectangle1.setArcWidth(15);
        rectangle1.setArcHeight(25);

        rectangle2.setArcWidth(15);
        rectangle2.setArcHeight(25);

        rectangle3.setArcWidth(15);
        rectangle3.setArcHeight(25);

        rectangle4.setArcWidth(15);
        rectangle4.setArcHeight(25);


        //rectangle 1 content

        Button text1 = new Button("Emergency");
        text1.setId("rectangle1Retrieve");
        text1.setTextFill(Color.WHITE);
        text1.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        text1.setTextFill(Color.WHITE);
        text1.setTextAlignment(TextAlignment.CENTER);
        StackPane textPane1 = new StackPane();
        textPane1.getChildren().addAll(rectangle1,text1);
        text1.setOnAction(e->{
        	hbox.getChildren().clear();
        	PieChartAnalysis pie = new PieChartAnalysis();
        	hbox.getChildren().addAll(table("emergency"), pie.pieChartAnalysis());
        });
        //rectangle 2 content
        Button text2 = new Button("Appointment");
        text2.setId("rectangle2Retrieve");
        text2.setTextFill(Color.WHITE);
        text2.setTextAlignment(TextAlignment.CENTER);
        text2.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        StackPane textPane2 = new StackPane();
        textPane2.getChildren().addAll(rectangle2,text2);
        text2.setOnAction(e->{
        	hbox.getChildren().clear();
        	hbox.getChildren().add(table("appointment"));
        });
        //rectangle 3 content

        Button text3 = new Button("Vaccination");
        text3.setTextFill(Color.WHITE);
        text3.setId("rectangle3Retrieve");
        text3.setTextAlignment(TextAlignment.CENTER);
        text3.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        StackPane textPane3 = new StackPane();
        textPane3.getChildren().addAll(rectangle3,text3);
        text3.setOnAction(e->{
        	hbox.getChildren().clear();
        	hbox.getChildren().add(table("vaccination"));
        });
        //Rectangle 4
        Button text4 = new Button("Contact");
        text4.setTextFill(Color.WHITE);
        text4.setId("rectangle4Retrieve");
        text4.setTextAlignment(TextAlignment.CENTER);
        text4.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        text4.setOnAction(e->{
        	hbox.getChildren().clear();
        	hbox.getChildren().add(table("contact"));
        });
        StackPane textPane4 = new StackPane();
        textPane4.getChildren().addAll(rectangle4,text4);
        //HBox for texts
        HBox hboxTabsContent = new HBox();
        hboxTabsContent.setSpacing(80);
        hboxTabsContent.setPadding(new Insets(10,10,10,10));
        hboxTabsContent.setAlignment(Pos.CENTER);
        hboxTabsContent.getChildren().addAll(textPane1,textPane2,textPane3,textPane4);

        // HBox for Rectangles
    
        Group group = new Group();
        hbox.setSpacing(5);
        hbox.setPadding(new Insets(10, 0, 0, 10));
        hbox.getChildren().addAll();
        group.getChildren().addAll(hbox);
        // pie chart analysis


       
        ImageView image = new ImageView(new Image("C:\\Users\\Dell\\Desktop/USLFLOGO.png"));
        HBox paneImage = new HBox();
        paneImage.getChildren().add(image);
        main.getChildren().addAll(image,hboxTabsContent,group);
        image.setId("bp2");
        main.setAlignment(Pos.CENTER);
        HomePage backToHomePage = new HomePage();
        Scene backHomeSceneFromDataBase = new Scene(backToHomePage.buildHome(),1000,545);
        main.setOnMouseClicked(e->{
            LoginPage.stage.setScene(backHomeSceneFromDataBase);
            backHomeSceneFromDataBase.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

        });
         return main;
     

    }
    public TableView table(String data_table) {

        ObservableList<ObservableList> data;

    

          TableView  table = new TableView();
          table.setMaxWidth(1200);
          Database connect = new Database();

    

           data = FXCollections.observableArrayList();
           try(Connection c = DriverManager
                   .getConnection(connect.url, connect.DatabaseUser, connect.DatabasePassword)){

             //SQL FOR SELECTING ALL OF CUSTOMER
             String SQL = "SELECT * from "+data_table;
             //ResultSet
             ResultSet rs = c.createStatement().executeQuery(SQL);

    

         
             for(int i=0 ; i<rs.getMetaData().getColumnCount(); i++){
                 //We are using non property style for making dynamic table
                 final int j = i;                
                 TableColumn col = new TableColumn(rs.getMetaData().getColumnName(i+1));
                 col.setCellValueFactory(new Callback<CellDataFeatures<ObservableList,String>,ObservableValue<String>>(){                    
                     public ObservableValue<String> call(CellDataFeatures<ObservableList, String> param) {                                                                                              
                         return new SimpleStringProperty(param.getValue().get(j).toString());                        
                     }                    
                 });

    

                 table.getColumns().addAll(col); 
             }

    

             /********************************
              * Data added to ObservableList *
              ********************************/
             while(rs.next()){
                 //Iterate Row
                 ObservableList<String> row = FXCollections.observableArrayList();
                 for(int i=1 ; i<=rs.getMetaData().getColumnCount(); i++){
                     //Iterate Column
                     row.add(rs.getString(i));
                 }
                 System.out.println("Row [1] added "+row );
                 data.add(row);

    

             }

    

             //FINALLY ADDED TO TableView
             table.setItems(data);

           }catch(Exception e){
               e.printStackTrace();
               System.out.println("Error on Building Data");             
           }
           RetrieveDataAdd back = new RetrieveDataAdd();
           Scene newwScene6 = new Scene(back.retrieveAdd(),1400,750);
           table.setOnMouseClicked(e->{
               LoginPage.stage.setScene(newwScene6);
               newwScene6.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

           });
           return table;

   }

}
