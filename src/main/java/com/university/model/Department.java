package com.university.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Department {
    private final StringProperty name;
    private final StringProperty shortName;
    private final StringProperty head;
    private final StringProperty phone;

    public Department() {
        this(null, null, null, null);
    }

    public Department(String name, String shortName, String head, String phone) {
        this.name = new SimpleStringProperty(name);
        this.shortName = new SimpleStringProperty(shortName);
        this.head = new SimpleStringProperty(head);
        this.phone = new SimpleStringProperty(phone);
    }

    public String getName() {
        return name.get();
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public StringProperty nameProperty() {
        return name;
    }

    public String getShortName() {
        return shortName.get();
    }

    public void setShortName(String shortName) {
        this.shortName.set(shortName);
    }

    public StringProperty shortNameProperty() {
        return shortName;
    }

    public String getHead() {
        return head.get();
    }

    public void setHead(String head) {
        this.head.set(head);
    }

    public StringProperty headProperty() {
        return head;
    }

    public String getPhone() {
        return phone.get();
    }

    public void setPhone(String phone) {
        this.phone.set(phone);
    }

    public StringProperty phoneProperty() {
        return phone;
    }

    @Override
    public String toString() {
        return name.get() + " (" + shortName.get() + ")";
    }
}