package org.example.controller.action;

import org.example.model.Model;
import org.example.model.MyShape;

import java.awt.*;
import java.awt.geom.Point2D;

public class ActionDraw implements ActionInterface{
    MyShape sampleShape;
    MyShape shape;
    MyShape currentShape;
    Point2D[] p;
    Model model;

    public void setSampleShape(MyShape sampleShape) {
        this.sampleShape = sampleShape;
    }

    public ActionDraw() {
        p = new Point2D[2];
    }

    public ActionDraw(  Model model, MyShape s) {
        shape = new MyShape();
        this.p = new Point2D[2];
        this.model = model;
        sampleShape = s;
    }

    public void setShape(MyShape shape) {
        this.sampleShape = shape;
    }
    public void stretchShape(Point2D point){
        p[1] = point;
       currentShape.setFrame(p);
    }
    public void createShape(Point2D point){
        p[0] = point;
        shape = sampleShape.clone();
        model.createCurrentShape(shape);
    }

    @Override
    public void mousePress(Point2D point) {
        p[0]=point;
        currentShape = sampleShape.clone();
        model.createCurrentShape(currentShape);
    }

    @Override
    public void mouseDragged(Point2D p) {
        stretchShape(p);
    }
}
