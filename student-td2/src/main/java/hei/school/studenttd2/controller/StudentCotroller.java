package hei.school.studenttd2.controller;

import hei.school.studenttd2.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    private List<Student> students = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome(@RequestParam String name) {
        return "Welcome " + name;
    }

    @PostMapping("/students")
    public List<Student> addStudents(@RequestBody List<Student> newStudents) {
        students.addAll(newStudents);
        return students;
    }

    @GetMapping("/students")
    public Object getStudents(@RequestHeader("Accept") String accept) {

        if (accept.equals("text/plain")) {
            StringBuilder result = new StringBuilder();

            for (Student s : students) {
                result.append(s.getFirstName())
                        .append(" ")
                        .append(s.getLastName())
                        .append("\n");
            }
            return result.toString();
        }

        return "Format non supporté";
    }
}
