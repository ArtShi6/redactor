package org.example.model;

import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RectangularShape;

public class MyShape {
    Color color;
    RectangularShape shape;

    public MyShape(RectangularShape s) {
        color = Color.GREEN;
        shape = s;
    }

    public MyShape() {
        color = Color.BLACK;
        shape = new Rectangle2D.Double();
    }

    public void setFrame(Point2D[] p) {
        shape.setFrameFromDiagonal(p[0],p[1]);
    }
    public MyShape clone(){
        MyShape s = new MyShape((RectangularShape)shape.clone());
        s.color = color;
        return s;
    }

    public void draw(Graphics2D g2) {
        Paint paint=g2.getPaint();
        g2.setColor(color);
        g2.draw(shape);

    }
}