/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.paintbrush;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.util.ArrayList;
/**
 *
 * @author nouran
 */

public class FreeHand extends Shape {
    private ArrayList<Point> points;
    
    public FreeHand(Point start, Color color, boolean dotted) {
        super(start, start, color, dotted, false);
        points = new ArrayList<>();
        points.add(start);
    }
    
    public void addPoint(Point p) {
        points.add(p);
    }
    
    @Override
    public void draw(Graphics2D g2d) {
    g2d.setColor(color);
    
    // Set stroke style (dotted or solid)
    if (isDotted) {
        float[] dashPattern = {10f, 10f};
        g2d.setStroke(new java.awt.BasicStroke(2f,
                                                java.awt.BasicStroke.CAP_BUTT,
                                                java.awt.BasicStroke.JOIN_MITER,
                                                10f, dashPattern, 0f));
    } else {
        g2d.setStroke(new java.awt.BasicStroke(2f));
    }
    
    // Draw lines connecting all points in the path
    for (int i = 0; i < points.size() - 1; i++) {
        Point p1 = points.get(i);
        Point p2 = points.get(i + 1);
        g2d.drawLine(p1.x, p1.y, p2.x, p2.y);
    }
}
}