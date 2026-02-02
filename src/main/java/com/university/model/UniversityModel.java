package com.university.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class UniversityModel {
    private final ObservableList<Faculty> faculties;
    private final ObservableList<Department> departments;

    public UniversityModel() {
        faculties = FXCollections.observableArrayList();
        departments = FXCollections.observableArrayList();
        loadSampleData();
    }

    private void loadSampleData() {
        faculties.add(new Faculty("Факультет компьютерных наук", "ФКН", "Иванов И.И.", "+7 (495) 111-22-33"));
        faculties.add(new Faculty("Инженерный факультет", "ИФ", "Петров П.П.", "+7 (495) 222-33-44"));
        faculties.add(new Faculty("Экономический факультет", "ЭФ", "Сидоров С.С.", "+7 (495) 333-44-55"));

        departments.add(new Department("Кафедра программирования", "КП", "Алексеев А.А.", "+7 (495) 444-55-66"));
        departments.add(new Department("Кафедра математики", "КМ", "Борисов Б.Б.", "+7 (495) 555-66-77"));
        departments.add(new Department("Кафедра физики", "КФ", "Васильев В.В.", "+7 (495) 666-77-88"));
    }

    public ObservableList<Faculty> getFaculties() {
        return faculties;
    }

    public ObservableList<Department> getDepartments() {
        return departments;
    }

    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeFaculty(Faculty faculty) {
        faculties.remove(faculty);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }
}