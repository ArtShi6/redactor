package org.example.model;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Collection;

public class Model {
    Collection<MyShape> list;
    MyShape etalon;
    MyShape currentShape;

    public Model() {
        list = new ArrayList<>();
        etalon = new MyShape(new Rectangle2D.Double());
    }

    public void addShape() {
        currentShape = (MyShape)etalon.clone();
        list.add(currentShape);
    }

    public void setFrame(Point2D[] p) {
        currentShape.setFrame(p);
    }

    public Collection<MyShape> getList() {
        return list;
    }

    public void createCurrentShape(MyShape shape) {
        currentShape = shape;
        list.add(currentShape);
    }
}