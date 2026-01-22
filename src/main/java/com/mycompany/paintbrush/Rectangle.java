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

public class Rectangle extends Shape {
    
    public Rectangle(Point start, Point end, Color color, boolean dotted, boolean filled) {
        super(start, end, color, dotted, filled);
    }
    
    @Override
public void draw(Graphics2D g2d) {
    g2d.setColor(color);
    
    // Calculate top-left corner and dimensions
    int x = Math.min(startPoint.x, endPoint.x);
    int y = Math.min(startPoint.y, endPoint.y);
    int width = Math.abs(endPoint.x - startPoint.x);
    int height = Math.abs(endPoint.y - startPoint.y);
    
    // Draw filled rectangle if filled checkbox is checked
    if (isFilled) {
        g2d.fillRect(x, y, width, height);
    } else {
        // Set stroke style (dotted or solid) for outline
        if (isDotted) {
            float[] dashPattern = {10f, 10f};
            g2d.setStroke(new java.awt.BasicStroke(2f,
                                                    java.awt.BasicStroke.CAP_BUTT,
                                                    java.awt.BasicStroke.JOIN_MITER,
                                                    10f, dashPattern, 0f));
        } else {
            g2d.setStroke(new java.awt.BasicStroke(2f));
        }
        
        g2d.drawRect(x, y, width, height);
    }
}
}
