package org.example.controller.action;

import org.example.model.Model;
import org.example.model.MyShape;

import java.awt.*;
import java.awt.geom.Point2D;

public interface ActionInterface {
    void mousePress(Point p);
    void mouseDragged(Point p);
    void setSampleShape(MyShape myShape);

    void setModel(Model model);
}
