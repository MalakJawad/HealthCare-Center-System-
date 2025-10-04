package application;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.TablePosition;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.ComboBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.StackPane;
import javafx.util.Callback;

public class Doctor {
    public StackPane getDoctorList() {

        TableView<Person> table = new TableView<Person>();

        // Editable
        table.setEditable(true);
        //Create Columns
        TableColumn<Person, String> fullNameCol //
                = new TableColumn<Person, String>("Full Name");
        TableColumn<Person, String> ageCol
                = new TableColumn<Person, String>("Time And Date ");
        TableColumn<Person, String> specializationCol
                = new TableColumn<Person, String>("Specialization");
        TableColumn<Person, String> phoneNumberCol
                = new TableColumn<Person, String>("Phone");
        TableColumn<Person, String> emailCol
                = new TableColumn<Person, String>("Email");
        TableColumn<Person, Gender> genderCol//
                = new TableColumn<Person, Gender>("Gender");
        TableColumn<Person, Boolean> vaccinationCol//
                = new TableColumn<Person, Boolean>("Vaccination");

        // ==== FULL NAME (TEXT FIELD) ===
        fullNameCol.setCellValueFactory(new PropertyValueFactory<>("fullName"));

        fullNameCol.setCellFactory(TextFieldTableCell.<Person>forTableColumn());

        fullNameCol.setMinWidth(200);

        // On Cell edit commit (for FullName column)
        fullNameCol.setOnEditCommit((CellEditEvent<Person, String> event) -> {
            TablePosition<Person, String> pos = event.getTablePosition();

            String newFullName = event.getNewValue();

            int row = pos.getRow();
            Person person = event.getTableView().getItems().get(row);

            person.setFullName(newFullName);
        });
        // ==== specialization (TEXT FIELD) ===
        specializationCol.setCellValueFactory(new PropertyValueFactory<>("address"));

        specializationCol.setCellFactory(TextFieldTableCell.<Person>forTableColumn());

        specializationCol.setMinWidth(200);

        // On Cell edit commit (for specialization column)
        specializationCol.setOnEditCommit((CellEditEvent<Person, String> event) -> {
            TablePosition<Person, String> pos = event.getTablePosition();

            String newSpecialization = event.getNewValue();

            int row = pos.getRow();
            Person person = event.getTableView().getItems().get(row);

            person.setDescription(newSpecialization);
        });
        // ==== age (TEXT FIELD) ===
        ageCol.setCellValueFactory(new PropertyValueFactory<>("age"));

        ageCol.setCellFactory(TextFieldTableCell.<Person>forTableColumn());

        ageCol.setMinWidth(200);

        // On Cell edit commit (for age column)
        ageCol.setOnEditCommit((CellEditEvent<Person, String> event) -> {
            TablePosition<Person, String> pos = event.getTablePosition();

            String newAge = event.getNewValue();

            int row = pos.getRow();
            Person person = event.getTableView().getItems().get(row);

            person.setAge(newAge);
        });
        // ==== Email (TEXT FIELD) ===
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        emailCol.setCellFactory(TextFieldTableCell.<Person>forTableColumn());

        emailCol.setMinWidth(200);

        // On Cell edit commit (for email column)
        emailCol.setOnEditCommit((CellEditEvent<Person, String> event) -> {
            TablePosition<Person, String> pos = event.getTablePosition();

            String newEmail = event.getNewValue();

            int row = pos.getRow();
            Person person = event.getTableView().getItems().get(row);

            person.setEmail(newEmail);
        });
        // ==== phone (TEXT FIELD) ===
        phoneNumberCol.setCellValueFactory(new PropertyValueFactory<>("phone"));

        phoneNumberCol.setCellFactory(TextFieldTableCell.<Person>forTableColumn());

        phoneNumberCol.setMinWidth(100);

        // On Cell edit commit (for phone column)
        phoneNumberCol.setOnEditCommit((CellEditEvent<Person, String> event) -> {
            TablePosition<Person, String> pos = event.getTablePosition();

            String newPhoneNumber = event.getNewValue();

            int row = pos.getRow();
            Person person = event.getTableView().getItems().get(row);

            person.setEmail(newPhoneNumber);
        });

        // ==== GENDER (COMBO BOX) ===

        ObservableList<Gender> genderList = FXCollections.observableArrayList(//
                Gender.values());

        genderCol.setCellValueFactory(new Callback<CellDataFeatures<Person, Gender>, ObservableValue<Gender>>() {

            @Override
            public ObservableValue<Gender> call(CellDataFeatures<Person, Gender> param) {
                Person person = param.getValue();
                // F,M
                String genderCode = person.getGender();
                Gender gender = Gender.getByCode(genderCode);
                return new SimpleObjectProperty<Gender>(gender);
            }
        });

        genderCol.setCellFactory(ComboBoxTableCell.forTableColumn(genderList));

        genderCol.setOnEditCommit((CellEditEvent<Person, Gender> event) -> {
            TablePosition<Person, Gender> pos = event.getTablePosition();

            Gender newGender = event.getNewValue();

            int row = pos.getRow();
            Person person = event.getTableView().getItems().get(row);

            person.setGender(newGender.getCode());
        });

        genderCol.setMinWidth(120);

        // ==== SINGLE? (CHECH BOX) ===
        vaccinationCol.setCellValueFactory(new Callback<CellDataFeatures<Person, Boolean>, ObservableValue<Boolean>>() {

            @Override
            public ObservableValue<Boolean> call(CellDataFeatures<Person, Boolean> param) {
                Person person = param.getValue();

                SimpleBooleanProperty booleanProp = new SimpleBooleanProperty(person.isVaccinated());

                // Note: singleCol.setOnEditCommit(): Not work for
                // CheckBoxTableCell.

                // When "Single?" column change.
                booleanProp.addListener(new ChangeListener<Boolean>() {

                    @Override
                    public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue,
                                        Boolean newValue) {
                        person.setVaccinated(newValue);
                    }
                });
                return booleanProp;
            }
        });

        vaccinationCol.setCellFactory(new Callback<TableColumn<Person, Boolean>, //
                TableCell<Person, Boolean>>() {
            @Override
            public TableCell<Person, Boolean> call(TableColumn<Person, Boolean> p) {
                CheckBoxTableCell<Person, Boolean> cell = new CheckBoxTableCell<Person, Boolean>();
                cell.setAlignment(Pos.CENTER);
                return cell;
            }
        });

        ObservableList<Person> list = getPersonList();
        table.setItems(list);

        table.getColumns().addAll(fullNameCol, genderCol, ageCol, phoneNumberCol, specializationCol, emailCol, vaccinationCol);


        StackPane root = new StackPane();
        root.setPadding(new Insets(30, 5, 5, 5));
        root.getChildren().add(table);


        return root;
    }

    private ObservableList<Person> getPersonList() {

        Person person1 = new Person("Susan Smith", Gender.FEMALE.getCode(), true, "Physciotherapist", "susansmith@gmail.com", "", "21");
        Person person2 = new Person("Anne McNeil", Gender.FEMALE.getCode(), true, "Heart and Lungs and Throat", "anneMcneil@hotmail.com", "", "21");
        Person person3 = new Person("Kenvin White", Gender.MALE.getCode(), false, "Cardiologist", "kevinwhite@gmail.com", "", "21");

        ObservableList<Person> list = FXCollections.observableArrayList(person1, person2, person3);
        return list;
    }

}