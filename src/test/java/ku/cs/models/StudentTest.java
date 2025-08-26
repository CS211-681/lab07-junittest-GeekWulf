package ku.cs.models;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {
    Student s;

    @BeforeEach
    void setUp() {
        s = new Student("6710450970", "TEST");
    }

    @Test
    @DisplayName("เพิ่มคะแนนเด็กน้อย") // เปลี่ยนชื่อ Test ตามที่เราต้องการได้
    void testAddScore(){
        s.addScore(45.15);
        assertEquals(45.15, s.getScore());

        System.out.println("✅ Test เพิ่มคะแนนนักเรียนได้");
    }

    @Test
    @DisplayName("คำนวณเกรด")
    void testCalculateScore(){
        s.addScore(1);
        assertEquals("F", s.getGrade());

        System.out.println("✅ Test คำนวณเกรดได้");
    }

    @Test
    @DisplayName("Test เปลี่ยนชื่อจริงไหม")
    void testChangeName() {
        s.changeName("TesTesTESttEsT"); // ชื่อใหม่
        assertEquals(true, s.isNameContains("TesTesTESttEsT"));

        System.out.println("✅ Test เปลี่ยนชื่อนักเรียนได้");
    }

    @Test
    @DisplayName("Test หาชื่อได้ถูกต้องไหม")
    void testIsNameContains() {
        assertEquals(true, s.isNameContains("t"));
        assertEquals(true, s.isNameContains("T"));
        assertEquals(true, s.isNameContains("Te"));
        assertEquals(true, s.isNameContains("eS"));

        assertEquals(false, s.isNameContains("vR"));

        System.out.println("✅ Test หาชื่อนักเรียนได้ถูกต้อง");
    }

    @Test
    @DisplayName("Test คะแนนเพิ่มขึ้นหลายรอบแล้วเกรดเปลี่ยนไหม")
    void testAddScoreMultipleTime() {
        s.addScore(49.99999); // 49.99999 -> F
        assertEquals("F", s.getGrade());

        s.addScore(0.00001); // 50.00000 -> D
        assertEquals("D", s.getGrade());

        s.addScore(9.00000); // 59.00000 -> D
        assertEquals("D", s.getGrade());

        s.addScore(10.99999); // 69.99999 -> C
        assertEquals("C", s.getGrade());

        s.addScore(0.00001); // 70.00000 -> B
        assertEquals("B", s.getGrade());

        System.out.println("✅ Test คะแนนเพิ่มขึ้นหลายรอบแล้วเกรดเปลี่ยนไหม");
    }

    @Test
    @DisplayName("isId ใช้ได้จริงไหม")
    void testIsId() {
        assertEquals(true, s.isId(s.getId()));

        String dummyID = "00000000";
        assertEquals(false, s.isId(dummyID));

        System.out.println("✅ Test หานักเรียนจาก Student ID");
    }
}