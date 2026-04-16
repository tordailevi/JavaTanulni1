package main;

import view.JFrameExtends;
import view.JFrameField;

import javax.swing.*;

public class Program {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new JFrameExtends().setVisible(true);
            new JFrameField().mutat();

        });



    }
}
