public class Student {
    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private String major;
    private double gpa;

    public Student(String studentId, String firstName, String lastName, String email, String major, double gpa) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.major = major;
        this.gpa = gpa;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public double getGpa() {
        return gpa;
    }

    public void updateGpa(double newGpa) {
        if (newGpa >= 0.0 && newGpa <= 4.0) {
            this.gpa = newGpa;
        } else {
            System.out.println("Hata: GPA 0.0 ile 4.0 arasında olmalıdır.");
        }
    }

    public void displayInfo() {
        System.out.println("Öğrenci ID: " + studentId);
        System.out.println("Ad Soyad: " + getFullName());
        System.out.println("E-posta: " + email);
        System.out.println("Bölüm: " + major);
        System.out.println("GPA: " + gpa);
    }

    public static void main(String[] args) {
        Student student1 = new Student(
            "2026001",
            "Ahmet",
            "Yılmaz",
            "ahmet.yilmaz@example.com",
            "Bilgisayar Mühendisliği",
            3.45
        );

        student1.displayInfo();
        student1.updateGpa(3.75);
        System.out.println("Yeni GPA: " + student1.getGpa());
    }
}