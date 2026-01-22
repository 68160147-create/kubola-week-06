import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab06_06 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("แกลเลอรีรูปภาพ 5 รูป");
        frame.setSize(700, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // แก้ไข Path ให้ตรงกับที่อยู่ไฟล์จริงของคุณ
        String[] images = {
                "images/pic1.jpg",
                "images/pic2.jpg",
                "images/pic3.jpg",
                "images/pic4.jpg",
                "images/pic5.jpg"
        };

        for (String path : images) {
            ImageIcon icon = new ImageIcon(path);
            // ตรวจสอบว่าโหลดรูปได้หรือไม่ ถ้าไม่ได้ให้ข้ามไป
            if (icon.getIconWidth() == -1) {
                System.out.println("หาไฟล์ไม่เจอ: " + path);
                continue;
            }

            Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            JLabel label = new JLabel(new ImageIcon(img));
            label.setCursor(new Cursor(Cursor.HAND_CURSOR));

            label.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    showLargeImage(path);
                }
            });

            panel.add(label);
        }

        frame.add(new JScrollPane(panel));
        frame.setLocationRelativeTo(null); // แสดงหน้าต่างหลักกลางจอ
        frame.setVisible(true);
    }

    private static void showLargeImage(String path) {
        JFrame imgFrame = new JFrame("รูปขนาดใหญ่ 800x800");
        imgFrame.setSize(850, 850); // เผื่อพื้นที่ขอบหน้าต่าง

        ImageIcon icon = new ImageIcon(path);

        // *** จุดสำคัญ: ต้องสั่ง Scale รูปให้เป็น 800x800 ตรงนี้ด้วย ***
        Image scaledImg = icon.getImage().getScaledInstance(800, 800, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(scaledImg));

        imgFrame.add(new JScrollPane(imgLabel));
        imgFrame.setLocationRelativeTo(null); // แสดงรูปใหญ่กลางจอ
        imgFrame.setVisible(true);
    }
}