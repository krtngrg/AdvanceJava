package MVC;

import MVC.Controller.StudentController;
import MVC.Model.StudentModel;
import MVC.View.StudentManagement;


public class App {
    public static void main(String[] args) {
        new StudentController(new StudentManagement(), new StudentModel());
    }
}
