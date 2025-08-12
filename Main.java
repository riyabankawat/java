import java.util.ArrayList;
import java.util.List;


    public class Main {
    public static void main(String[] args) {
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student("Riya", 101, 20, "A"));
        
        StudentS service = new StudentS();

        service.sortByName(studentList);
        service.sortByAge(studentList);
        service.sortBySection(studentList);
    }
}


