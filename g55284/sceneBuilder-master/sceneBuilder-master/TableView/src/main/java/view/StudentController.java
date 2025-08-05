package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;

public class StudentController {

    @FXML
    private Button boutonAdd;

    @FXML
    private TextField nom;

    @FXML
    private TextField numero;

    @FXML
    private TextField prenom;

    @FXML
    private TableView<Student> tableViewStudents;

    @FXML
    private TableColumn<Student, Integer> numCol;

    @FXML
    private TableColumn<Student, String> prenomCol;

    @FXML
    private TableColumn<Student, String> nomCol;

    // Liste observable des étudiants pour la TableView
    private ObservableList<Student> studentList;

    @FXML
    private void initialize() {
        // Associez les colonnes avec les propriétés de Student

        studentList = FXCollections.observableArrayList();

        numCol.setCellValueFactory(new PropertyValueFactory<Student,Integer>("num"));
        prenomCol.setCellValueFactory(new PropertyValueFactory<Student, String>("firstname"));
        nomCol.setCellValueFactory(new PropertyValueFactory<Student, String>("lastname"));

        tableViewStudents.setItems(studentList);
    }

    @FXML
    private void onAddButtonClicked(javafx.event.ActionEvent event) {
        /*try {
            int numValue = Integer.parseInt(numero.getText());
            String firstnameValue = prenom.getText();
            String lastnameValue = nom.getText();

            Student newStudent = new Student(numValue, firstnameValue, lastnameValue);
            tableViewStudents.getItems().add(newStudent);

            // Clear the text fields after adding
            numero.clear();
            prenom.clear();
            nom.clear();
        } catch (NumberFormatException e) {
            // Gérer l'exception si le numéro n'est pas un entier valide
            System.out.println("Le numéro doit être un entier.");
        }*/


        try{
            studentList.add(new Student(Integer.parseInt(numero.getText()), prenom.getText(), nom.getText()));

            // Clear the text fields after adding
            numero.clear();
            prenom.clear();
            nom.clear();
        } catch (NumberFormatException e){
            System.out.println("Le numéro doit être un entier.");
            numero.setText("Erreur : nombre");
        }
    }

}
