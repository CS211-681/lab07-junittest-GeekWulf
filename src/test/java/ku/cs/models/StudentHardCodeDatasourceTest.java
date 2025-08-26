package ku.cs.models;

import ku.cs.services.StudentHardCodeDatasource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class StudentHardCodeDatasourceTest {
    StudentHardCodeDatasource datasource;
    StudentList list;

    @BeforeEach
    void setUp() {
        datasource = new StudentHardCodeDatasource();
        list = datasource.readData();
    }

    @Test
    @DisplayName("Test เรียกดูคะแนนนักเรียนจาก Hard Code Datasource")
    void getStudentScoreThroughDatasource() {
        assertEquals(0, list.getStudents().get(0).getScore());
        assertEquals(0, list.getStudents().get(1).getScore());
        assertEquals(0, list.getStudents().get(2).getScore());
        assertEquals(0, list.getStudents().get(3).getScore());

        System.out.println("✅ Test เรียกดูคะแนนนักเรียนจาก Hard Code Datasource");
    }

    @Test
    @DisplayName("Test จัดการคะแนนนักเรียนจาก Hard Code Datasource")
    void manageStudentScoreThroughDatasource() {
        assertEquals(0, list.getStudents().get(0).getScore());

        list.getStudents().get(0).addScore(30);
        assertEquals(30, list.getStudents().get(0).getScore());
        assertEquals("F", list.getStudents().get(0).getGrade());

        list.getStudents().get(1).addScore(79.9999);
        assertEquals(79.9999, list.getStudents().get(1).getScore());
        assertEquals("B", list.getStudents().get(1).getGrade());

        list.getStudents().get(2).addScore(51.2413);
        assertEquals(51.2413, list.getStudents().get(2).getScore());
        assertEquals("D", list.getStudents().get(2).getGrade());

        list.getStudents().get(3).addScore(81.8752);
        assertEquals(81.8752, list.getStudents().get(3).getScore());
        assertEquals("A", list.getStudents().get(3).getGrade());

        System.out.println("✅ Test จัดการคะแนนนักเรียนจาก Hard Code Datasource");
    }

    @Test
    @DisplayName("Test จัดการชื่อนักเรียนนักเรียนจาก Hard Code Datasource")
    void manageStudentNameThroughDatasource() {
        assertEquals(0, list.getStudents().get(0).getScore());

        list.getStudents().get(0).changeName("Fifth");
        assertEquals("Fifth", list.getStudents().get(0).getName());

        list.getStudents().get(0).changeName("Sixth");
        assertEquals("Sixth", list.getStudents().get(0).getName());

        System.out.println("✅ Test จัดการชื่อนักเรียนนักเรียนจาก Hard Code Datasource");
    }
}
