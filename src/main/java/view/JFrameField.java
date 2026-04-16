package view;

import javax.swing.*;

public class JFrameField {
    private JFrame frame;

    public JFrameField() {
        this.frame = new JFrame("GUI 2 - Gyerek ablak");

        frame.setSize(400,500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JButton b = new JButton("Nyomj meg!");
        frame.add(b);

        b.addActionListener((actionEvent) -> megnyomas());

        frame.setContentPane(new AnimatedBackgroundPanel());
    }

    public void mutat() {
        frame.setVisible(true);
    }

    private void megnyomas() {
        JOptionPane.showMessageDialog(frame, "Megnyomtál!");
    }
}
