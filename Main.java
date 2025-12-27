import interfaces.IStudy;
import interfaces.IWork;
import models.Employee;
import models.Human;
import models.Student;

public class Main {
    public static void main(String[] args) {
        Student student = new Student(20, "Ali", true, "IT", 3.5f);
        Human employeeHuman = new Employee(30, "Dana", false, "Manager", 15.5f);
        IWork employeeWork = new Employee(40, "Serik", true, "Engineer", 20f);
        student.introduce();
        student.getRole();
        student.study();
        student.takeExam();
        student.showUniversity();

        System.out.println();

        employeeHuman.introduce();
        employeeHuman.getRole();

        System.out.println();

        employeeWork.work();
        System.out.println("Salary: " + employeeWork.calculateSalary());
        IStudy studyRef = student;
        studyRef.study();
    }
}
