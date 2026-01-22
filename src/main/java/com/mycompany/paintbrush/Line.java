/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.paintbrush;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
/**
 *
 * @author nouran
 */


public class Line extends Shape {
    
    public Line(Point start, Point end, Color color, boolean dotted) {
        super(start, end, color, dotted, false); // Lines can't be filled
    }
    
    @Override
public void draw(Graphics2D g2d) {
    g2d.setColor(color);
    
    // Set stroke style (dotted or solid)
    if (isDotted) {
        float[] dashPattern = {10f, 10f}; // 10 pixels on, 10 pixels off
        g2d.setStroke(new java.awt.BasicStroke(2f, 
                                                java.awt.BasicStroke.CAP_BUTT,
                                                java.awt.BasicStroke.JOIN_MITER,
                                                10f, dashPattern, 0f));
    } else {
        g2d.setStroke(new java.awt.BasicStroke(2f)); // Solid line, 2 pixels thick
    }
    
    // Draw the line from start to end point
    g2d.drawLine(startPoint.x, startPoint.y, endPoint.x, endPoint.y);
}
}