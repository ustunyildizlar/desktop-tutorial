import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentGUI extends JFrame {
    private JTextField txtId, txtFirstName, txtLastName, txtEmail, txtMajor, txtGpa;
    private JTextArea txtOutput;
    private Student currentStudent;

    public StudentGUI() {
        setTitle("Student Management System");
        setSize(450, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Form Paneli
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Öğrenci ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Ad:"));
        txtFirstName = new JTextField();
        formPanel.add(txtFirstName);

        formPanel.add(new JLabel("Soyad:"));
        txtLastName = new JTextField();
        formPanel.add(txtLastName);

        formPanel.add(new JLabel("E-posta:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Bölüm:"));
        txtMajor = new JTextField();
        formPanel.add(txtMajor);

        formPanel.add(new JLabel("GPA (0.0 - 4.0):"));
        txtGpa = new JTextField();
        formPanel.add(txtGpa);

        add(formPanel, BorderLayout.NORTH);

        // Buton Paneli
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnCreate = new JButton("Öğrenci Oluştur");
        JButton btnUpdateGpa = new JButton("GPA Güncelle");
        buttonPanel.add(btnCreate);
        buttonPanel.add(btnUpdateGpa);

        add(buttonPanel, BorderLayout.CENTER);

        // Çıktı Alanı
        txtOutput = new JTextArea(10, 35);
        txtOutput.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Öğrenci Bilgileri"));
        add(scrollPane, BorderLayout.SOUTH);

        // Öğrenci Oluşturma Butonu Aksiyonu
        btnCreate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String id = txtId.getText();
                    String firstName = txtFirstName.getText();
                    String lastName = txtLastName.getText();
                    String email = txtEmail.getText();
                    String major = txtMajor.getText();
                    double gpa = Double.parseDouble(txtGpa.getText());

                    if (gpa < 0.0 || gpa > 4.0) {
                        txtOutput.setText("Hata: GPA 0.0 ile 4.0 arasında olmalıdır.");
                        return;
                    }

                    currentStudent = new Student(id, firstName, lastName, email, major, gpa);
                    txtOutput.setText(
                        "Öğrenci Başarıyla Oluşturuldu!\n" +
                        "-----------------------------\n" +
                        "Ad Soyad: " + currentStudent.getFullName() + "\n" +
                        "GPA: " + currentStudent.getGpa()
                    );
                } catch (NumberFormatException ex) {
                    txtOutput.setText("Hata: Lütfen GPA alanına geçerli bir sayı girin (ör. 3.45).");
                }
            }
        });

        // GPA Güncelleme Butonu Aksiyonu
        btnUpdateGpa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currentStudent == null) {
                    txtOutput.setText("Hata: Önce bir öğrenci oluşturmalısınız.");
                    return;
                }
                try {
                    double newGpa = Double.parseDouble(txtGpa.getText());
                    if (newGpa >= 0.0 && newGpa <= 4.0) {
                        currentStudent.updateGpa(newGpa);
                        txtOutput.setText(
                            "GPA Güncellendi!\n" +
                            "-----------------------------\n" +
                            "Ad Soyad: " + currentStudent.getFullName() + "\n" +
                            "Yeni GPA: " + currentStudent.getGpa()
                        );
                    } else {
                        txtOutput.setText("Hata: GPA 0.0 ile 4.0 arasında olmalıdır.");
                    }
                } catch (NumberFormatException ex) {
                    txtOutput.setText("Hata: Lütfen geçerli bir GPA sayısı girin.");
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentGUI().setVisible(true);
        });
    }
}