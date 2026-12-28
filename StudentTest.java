import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    void testGetFullName() {
        Student student = new Student("2026001", "Ahmet", "Yılmaz", "ahmet@example.com", "Bilgisayar Müh.", 3.45);
        assertEquals("Ahmet Yılmaz", student.getFullName());
    }

    @Test
    void testUpdateGpaValid() {
        Student student = new Student("2026001", "Ahmet", "Yılmaz", "ahmet@example.com", "Bilgisayar Müh.", 3.45);
        student.updateGpa(3.80);
        assertEquals(3.80, student.getGpa());
    }

    @Test
    void testUpdateGpaInvalid() {
        Student student = new Student("2026001", "Ahmet", "Yılmaz", "ahmet@example.com", "Bilgisayar Müh.", 3.45);
        student.updateGpa(5.0); // Geçersiz not, değişmemeli
        assertEquals(3.45, student.getGpa());
    }
}