package MVC.Controller;

import MVC.Model.Student;
import MVC.Model.StudentModel;
import MVC.View.StudentManagement;

public class StudentController {
StudentManagement form1;
StudentModel model1;
    public StudentController(StudentManagement form1,StudentModel model1) {
        this.form1=form1;
        this.model1=model1;
        form1.addBtn.addActionListener(e-> {
                    createStudent();
                }
        );
    }

    public void createStudent(){
        String formID = form1.id.getText();
        String formName= form1.name.getText();
        String formEmail=  form1.email.getText();

        String formAddress = form1.address.getText();
        Student std1= new Student();
        std1.setId(Integer.parseInt(formID));
        std1.setName(formName);
        std1.setEmail(formEmail);
        std1.setAddress(formAddress);
        model1.insertStudent(std1);
    }
}
