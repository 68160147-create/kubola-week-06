import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Lab06_08 {


    public static void main(String[] args) {


        JFrame frame = new JFrame("ปุ่มรูปภาพ");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());


        String[] images = {
                "images/pic1.jpg",
                "images/pic2.jpg",
                "images/pic3.jpg"
        };


        for (String path : images) {


            // โหลดและย่อรูปสำหรับปุ่ม
            ImageIcon icon = new ImageIcon(path);
            Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            JButton button = new JButton(new ImageIcon(img));


            // เอาขอบและพื้นหลังออก (ดูเป็นรูปอย่างเดียว)
            button.setBorder(null);
            button.setContentAreaFilled(false);


            // เมื่อคลิกปุ่ม
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    showLargeImage(path);
                }
            });


            panel.add(button);
        }


        frame.add(panel);
        frame.setVisible(true);
    }


    // แสดงรูปขนาดใหญ่
    private static void showLargeImage(String path) {


        JFrame imgFrame = new JFrame("รูปขนาดใหญ่");
        imgFrame.setSize(500, 500);


        ImageIcon icon = new ImageIcon(path);
        JLabel label = new JLabel(icon);


        imgFrame.add(new JScrollPane(label));
        imgFrame.setVisible(true);
    }
}
