package com.university.controller;

import com.university.model.UniversityModel;
import com.university.model.Department;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class DepartmentController {
    @FXML private TextField nameField;
    @FXML private TextField shortNameField;
    @FXML private TextField headField;
    @FXML private TextField phoneField;
    @FXML private Button saveButton;
    @FXML private Button cancelButton;

    private Stage dialogStage;
    private Department department;
    private UniversityModel model;
    private boolean okClicked = false;

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public void setDepartment(Department department) {
        this.department = department;
        if (department != null) {
            nameField.setText(department.getName());
            shortNameField.setText(department.getShortName());
            headField.setText(department.getHead());
            phoneField.setText(department.getPhone());
        }
    }

    public void setModel(UniversityModel model) {
        this.model = model;
    }

    public boolean isOkClicked() {
        return okClicked;
    }

    @FXML
    private void handleSave() {
        if (isInputValid()) {
            if (department == null) {
                department = new Department();
            }
            department.setName(nameField.getText());
            department.setShortName(shortNameField.getText());
            department.setHead(headField.getText());
            department.setPhone(phoneField.getText());

            if (!model.getDepartments().contains(department)) {
                model.addDepartment(department);
            }

            okClicked = true;
            dialogStage.close();
        }
    }

    @FXML
    private void handleCancel() {
        dialogStage.close();
    }

    private boolean isInputValid() {
        String errorMessage = "";

        if (nameField.getText() == null || nameField.getText().isEmpty()) {
            errorMessage += "Введите название кафедры!\n";
        }
        if (shortNameField.getText() == null || shortNameField.getText().isEmpty()) {
            errorMessage += "Введите сокращенное название!\n";
        }
        if (headField.getText() == null || headField.getText().isEmpty()) {
            errorMessage += "Введите ФИО заведующего!\n";
        }
        if (phoneField.getText() == null || phoneField.getText().isEmpty()) {
            errorMessage += "Введите телефон!\n";
        }

        if (errorMessage.isEmpty()) {
            return true;
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(dialogStage);
            alert.setTitle("Ошибка ввода");
            alert.setHeaderText("Пожалуйста, исправьте ошибки");
            alert.setContentText(errorMessage);
            alert.showAndWait();
            return false;
        }
    }
}