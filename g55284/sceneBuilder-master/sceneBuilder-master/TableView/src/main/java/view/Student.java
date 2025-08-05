package view;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Student {
    int num;
    String firstname, lastname;
    public Student (int num, String firstname, String lastname){
        this.num = num;
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public int getNum() {
        return num;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

}
