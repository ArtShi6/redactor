package org.example.controller;

import org.example.controller.action.ActionDraw;
import org.example.controller.action.ActionInterface;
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
    ActionInterface actionInterface;

    public Controller() {
        panel = new MyPanel(this);
        model = new Model();
        myFrame = new MyFrame(panel);
       actionInterface = new ActionDraw(model,new MyShape(new Ellipse2D.Double()));

       
    }

    public void setActionInterface(ActionInterface actionInterface) {
        this.actionInterface = actionInterface;
    }

    public void mousePressed(Point point) {
        actionInterface.mousePress((Point2D)point);

    }

    public void mouseDragget(Point point) {
        actionInterface.mouseDragged((Point2D)point);
    }
    public Collection<MyShape> translate(){
        return model.getList();
    }
}