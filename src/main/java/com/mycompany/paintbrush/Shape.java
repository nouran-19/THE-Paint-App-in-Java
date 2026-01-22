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

public abstract class Shape {
    protected Point startPoint;
    protected Point endPoint;
    protected Color color;
    protected boolean isDotted;
    protected boolean isFilled;
    
    public Shape(Point start, Point end, Color color, boolean dotted, boolean filled) {
        this.startPoint = start;
        this.endPoint = end;
        this.color = color;
        this.isDotted = dotted;
        this.isFilled = filled;
    }
    
    // Abstract method - each shape implements its own drawing
    public abstract void draw(Graphics2D g2d);
    
    // Getters and Setters
    public void setEndPoint(Point end) {
        this.endPoint = end;
    }
    
    public Point getStartPoint() {
        return startPoint;
    }
    
    public Point getEndPoint() {
        return endPoint;
    }
}
