package ku.cs.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class StudentListTest {
    StudentList studentList = new StudentList();

    @BeforeEach
    void setUp() {
        studentList = new StudentList();
    }

    @Test
    @DisplayName("Test การเพิ่มนักเรียน")
    void testAddStudent() {
        studentList.addNewStudent("00001", "Tom", 20.222);
        studentList.addNewStudent("00002", "Jerry", 69.111);
        studentList.addNewStudent("00003", "Spike");

        assertEquals(20.222, studentList.getStudents().get(0).getScore());
        assertEquals(69.111, studentList.getStudents().get(1).getScore());
        assertEquals(0, studentList.getStudents().get(2).getScore());

        System.out.println("✅ Test การเพิ่มนักเรียน");
    }

    @Test
    @DisplayName("Test หาชื่อเจอไหม")
    void testFindStudentById() {
        studentList.addNewStudent("00001", "Name_1");
        studentList.addNewStudent("00002", "Name_2");
        studentList.addNewStudent("00003", "Name_3");
        studentList.addNewStudent("00004", "Name_4");

        ArrayList<Student> students = studentList.getStudents();
        Student targetStudent = students.get(0);

        assertEquals(targetStudent, studentList.findStudentById("00001")); // return object
        assertEquals(null, studentList.findStudentById("00005")); // return null

        System.out.println("✅ Test หาชื่อเจอไหม");
    }

    @Test
    @DisplayName("Test ชื่อที่ filter มาตรงกันกับที่ต้องการไหม")
    void testFilterStudentByName() {
        studentList.addNewStudent("00001", "Tom");
        studentList.addNewStudent("00002", "Tim");
        studentList.addNewStudent("00003", "June");
        studentList.addNewStudent("00004", "Note");

        StudentList filteredStudentList = studentList.filterByName("T"); // [Tom, Tim]

        assertEquals(true, studentList.getStudents().get(0).isId(filteredStudentList.getStudents().get(0).getId()));
        assertEquals(true, studentList.getStudents().get(1).isId(filteredStudentList.getStudents().get(1).getId()));

        System.out.println("✅ Test ชื่อที่ filter ตรงกันกับที่ต้องการไหม");
    }

    @Test
    @DisplayName("Test ให้คะแนนนักเรียน")
    void testGiveScoreToStudent() {
        studentList.addNewStudent("00001", "Tom");
        studentList.addNewStudent("00002", "Tim");
        studentList.addNewStudent("00003", "June");
        studentList.addNewStudent("00004", "Note");

        studentList.giveScoreToId("00002", 20);
        assertEquals(20, studentList.getStudents().get(1).getScore());

        studentList.giveScoreToId("00001", 99.999);
        assertEquals(99.999, studentList.getStudents().get(0).getScore());

        studentList.giveScoreToId("00004", 50.111);
        assertEquals(50.111, studentList.getStudents().get(3).getScore());

        studentList.giveScoreToId("00003", 11.248);
        assertEquals(11.248, studentList.getStudents().get(2).getScore());

        System.out.println("✅ Test ให้คะแนนนักเรียน");
    }

    @Test
    @DisplayName("Test ดูเกรดของนักเรียนแต่ละคนได้หรือไม่")
    void testViewGraddOfId() {
        studentList.addNewStudent("00001", "Tom");
        studentList.addNewStudent("00002", "Tim");

        for (Student s : studentList.getStudents()) {
            assertEquals(s.getGrade(), studentList.viewGradeOfId(s.getId()));
        }

        System.out.println("✅ Test ดูเกรดของนักเรียนแต่ละคนได้หรือไม่");
    }
}