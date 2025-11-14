package org.example.view;

import org.example.controller.Controller;

import javax.swing.*;
import java.awt.*;

public class MyFrame extends JFrame {
    MyPanel myPanel; // usage
    Controller controller;

    public MyFrame(MyPanel myPanel, Controller c) throws HeadlessException {
        this.myPanel = myPanel;
        add(myPanel);
        controller = c;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setSize(500, 500);
    }
}