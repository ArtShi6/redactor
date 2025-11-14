package org.example.controller;

import org.example.controller.action.ActionDraw;
import org.example.controller.action.ActionInterface;
import org.example.controller.state.State;
import org.example.model.Model;
import org.example.model.MyShape;
import org.example.view.MyFrame;
import org.example.view.MyPanel;

import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.util.Collection;

public class Controller {
    MyPanel panel;
    MyFrame myFrame;
    MyShape myShape;
    Model model;
    State state;
   // ActionInterface actionInterface;

    public Controller() {
        panel = new MyPanel(this);
        model = new Model();
        state = new State(model);
        myFrame = new MyFrame(panel,state);



    }



    public void mousePressed(Point point) {
       state.getAction().mousePress(point);

    }

    public void mouseDragged(Point point) {
        state.getAction().mouseDragged(point);
    }
    public Collection<MyShape> translate(){
        return model.getList();
    }
}