package com.university.controller;

import com.university.model.UniversityModel;
import com.university.model.Faculty;
import com.university.model.Department;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {
    @FXML private BorderPane mainPane;
    @FXML private TableView<Faculty> facultyTable;
    @FXML private TableColumn<Faculty, String> facultyNameColumn;
    @FXML private TableColumn<Faculty, String> facultyShortNameColumn;
    @FXML private TableColumn<Faculty, String> facultyDeanColumn;
    @FXML private TableView<Department> departmentTable;
    @FXML private TableColumn<Department, String> departmentNameColumn;
    @FXML private TableColumn<Department, String> departmentShortNameColumn;
    @FXML private TableColumn<Department, String> departmentHeadColumn;
    @FXML private Label facultyCountLabel;
    @FXML private Label departmentCountLabel;

    private UniversityModel model;

    public void setModel(UniversityModel model) {
        this.model = model;
        initializeTables();
        updateCounters();
    }

    @FXML
    private void initialize() {
        facultyNameColumn.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        facultyShortNameColumn.setCellValueFactory(cellData -> cellData.getValue().shortNameProperty());
        facultyDeanColumn.setCellValueFactory(cellData -> cellData.getValue().deanProperty());

        departmentNameColumn.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        departmentShortNameColumn.setCellValueFactory(cellData -> cellData.getValue().shortNameProperty());
        departmentHeadColumn.setCellValueFactory(cellData -> cellData.getValue().headProperty());
    }

    private void initializeTables() {
        facultyTable.setItems(model.getFaculties());
        departmentTable.setItems(model.getDepartments());
    }

    private void updateCounters() {
        facultyCountLabel.setText("Факультетов: " + model.getFaculties().size());
        departmentCountLabel.setText("Кафедр: " + model.getDepartments().size());
    }

    @FXML
    private void handleAddFaculty() {
        showFacultyDialog(null);
    }

    @FXML
    private void handleEditFaculty() {
        Faculty selectedFaculty = facultyTable.getSelectionModel().getSelectedItem();
        if (selectedFaculty != null) {
            showFacultyDialog(selectedFaculty);
        } else {
            showAlert("Выберите факультет для редактирования");
        }
    }

    @FXML
    private void handleDeleteFaculty() {
        Faculty selectedFaculty = facultyTable.getSelectionModel().getSelectedItem();
        if (selectedFaculty != null) {
            model.removeFaculty(selectedFaculty);
            updateCounters();
        } else {
            showAlert("Выберите факультет для удаления");
        }
    }

    @FXML
    private void handleAddDepartment() {
        showDepartmentDialog(null);
    }

    @FXML
    private void handleEditDepartment() {
        Department selectedDepartment = departmentTable.getSelectionModel().getSelectedItem();
        if (selectedDepartment != null) {
            showDepartmentDialog(selectedDepartment);
        } else {
            showAlert("Выберите кафедру для редактирования");
        }
    }

    @FXML
    private void handleDeleteDepartment() {
        Department selectedDepartment = departmentTable.getSelectionModel().getSelectedItem();
        if (selectedDepartment != null) {
            model.removeDepartment(selectedDepartment);
            updateCounters();
        } else {
            showAlert("Выберите кафедру для удаления");
        }
    }

    private void showFacultyDialog(Faculty faculty) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/FacultyView.fxml"));
            Parent root = loader.load();

            FacultyController controller = loader.getController();
            controller.setFaculty(faculty);
            controller.setModel(model);

            Stage dialogStage = new Stage();
            dialogStage.setTitle(faculty == null ? "Добавить факультет" : "Редактировать факультет");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(mainPane.getScene().getWindow());
            dialogStage.setScene(new Scene(root));

            controller.setDialogStage(dialogStage);
            dialogStage.showAndWait();
            updateCounters();

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Ошибка загрузки диалога");
        }
    }

    private void showDepartmentDialog(Department department) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DepartmentView.fxml"));
            Parent root = loader.load();

            DepartmentController controller = loader.getController();
            controller.setDepartment(department);
            controller.setModel(model);

            Stage dialogStage = new Stage();
            dialogStage.setTitle(department == null ? "Добавить кафедру" : "Редактировать кафедру");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(mainPane.getScene().getWindow());
            dialogStage.setScene(new Scene(root));

            controller.setDialogStage(dialogStage);
            dialogStage.showAndWait();
            updateCounters();

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Ошибка загрузки диалога");
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Внимание");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}