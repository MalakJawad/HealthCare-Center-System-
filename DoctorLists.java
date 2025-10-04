package application;
import java.util.Arrays;
import java.util.List;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.TreeCell;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.layout.VBox;

public class DoctorLists extends Application {



    List<Employee> employees = Arrays.<Employee>asList(
            new Employee("On : Available on Monday 12:30pm->15:45pm", "Maroun Abi Assaf"),
            new Employee("Email : marounabiassaf@gmail.com", "Maroun Abi Assaf"),
            new Employee("Vaccinated", "Maroun Abi Assaf"),
            new Employee("On : Available on Tuesday 10:30pm->12:45pm", "Charbel Gemayel"),
            new Employee("Email : charbelgmayel@gmail.com", "Charbel Gemayel"),
            new Employee("Not Vaccinated", "Charbel Gemayel"),
            new Employee("On : Available on Monday 10:30pm->12:45pm", "Marie Saade"),
            new Employee("Email : mariesaade@gmail.com", "Marie Saade"),
            new Employee("Vaccinated", "Marie Saade"));
    TreeItem<String> rootNode;
    TreeItem<String> rootNode2;
    public static void main(String[] args) {
        Application.launch(args);
    }

    public DoctorLists() {
        this.rootNode = new TreeItem<>("Internal Medicine");
        this.rootNode2 = new TreeItem<>("Physiotherapists");
    }

    @Override
    public void start(Stage stage) {
        rootNode.setExpanded(true);
        rootNode2.setExpanded(false);
        for (Employee employee : employees) {
            TreeItem<String> empLeaf = new TreeItem<>(employee.getName());
            boolean found = false;
            for (TreeItem<String> depNode : rootNode.getChildren()) {
                if (depNode.getValue().contentEquals(employee.getDepartment())){
                    depNode.getChildren().add(empLeaf);
                    found = true;
                    break;
                }
            }
            if (!found) {
                TreeItem<String> depNode = new TreeItem<>(
                        employee.getDepartment()
                );
                rootNode.getChildren().add(depNode);
                depNode.getChildren().add(empLeaf);
            }
        }
        for (Employee employee : employees) {
            TreeItem<String> empLeaf2 = new TreeItem<>(employee.getName());
            boolean found = false;
            for (TreeItem<String> depNode2 : rootNode2.getChildren()) {
                if (depNode2.getValue().contentEquals(employee.getDepartment())){
                    depNode2.getChildren().add(empLeaf2);
                    found = true;
                    break;
                }
            }
            if (!found) {
                TreeItem<String> depNode2 = new TreeItem<>(
                        employee.getDepartment()
                );
                rootNode2.getChildren().add(depNode2);
                depNode2.getChildren().add(empLeaf2);
            }
        }

        stage.setTitle("Doctor list :");
        VBox box = new VBox();
        final Scene scene = new Scene(box, 600, 300);
        scene.setFill(Color.LIGHTGRAY);

        TreeView<String> treeView = new TreeView<>(rootNode);
        TreeView<String> treeView2 = new TreeView<>(rootNode2);
        treeView.setEditable(true);
        treeView.setCellFactory((TreeView<String> p) ->
                new TextFieldTreeCellImpl());
        treeView2.setCellFactory((TreeView<String> p) ->
                new TextFieldTreeCellImpl());
        box.getChildren().addAll(treeView,treeView2);
        stage.setScene(scene);
        stage.show();
    }

    private final class TextFieldTreeCellImpl extends TreeCell<String> {

        private TextField textField;

        public TextFieldTreeCellImpl() {
        }

        @Override
        public void startEdit() {
            super.startEdit();

            if (textField == null) {
                createTextField();
            }
            setText(null);
            setGraphic(textField);
            textField.selectAll();
        }

        @Override
        public void cancelEdit() {
            super.cancelEdit();
            setText((String) getItem());
            setGraphic(getTreeItem().getGraphic());
        }

        @Override
        public void updateItem(String item, boolean empty) {
            super.updateItem(item, empty);

            if (empty) {
                setText(null);
                setGraphic(null);
            } else {
                if (isEditing()) {
                    if (textField != null) {
                        textField.setText(getString());
                    }
                    setText(null);
                    setGraphic(textField);
                } else {
                    setText(getString());
                    setGraphic(getTreeItem().getGraphic());
                }
            }
        }

        private void createTextField() {
            textField = new TextField(getString());
            textField.setOnKeyReleased((KeyEvent t) -> {
                if (t.getCode() == KeyCode.ENTER) {
                    commitEdit(textField.getText());
                } else if (t.getCode() == KeyCode.ESCAPE) {
                    cancelEdit();
                }
            });
        }

        private String getString() {
            return getItem() == null ? "" : getItem().toString();
        }
    }

    public static class Employee {

        private final SimpleStringProperty name;
        private final SimpleStringProperty department;

        private Employee(String name, String department) {
            this.name = new SimpleStringProperty(name);
            this.department = new SimpleStringProperty(department);
        }

        public String getName() {
            return name.get();
        }

        public void setName(String fName) {
            name.set(fName);
        }

        public String getDepartment() {
            return department.get();
        }

        public void setDepartment(String fName) {
            department.set(fName);
        }
    }
}