package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JFrameExtends extends JFrame {

    public JFrameExtends() {
        setTitle("GUI 1 - Fő ablak");
        setSize(400,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton b = new JButton("Nyomj meg!");
        add(b);

        b.addActionListener((actionEvent) -> {
            megnyomas();
        });

        b.addActionListener((actionEvent) -> megnyomas());

    }

    private void megnyomas() {
        JOptionPane.showMessageDialog(this, "Megnyomtál!");
    }
}
