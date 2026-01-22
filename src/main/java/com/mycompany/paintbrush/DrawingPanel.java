/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.paintbrush;


import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.Vector;

/**
 *
 * @author nouran
 */

public class DrawingPanel extends JPanel {
    private Vector<Shape> shapes;
    private Shape currentShape;
    private boolean isDrawing;
    
    // Current drawing state
    private int currentMode;  // Will hold DrawMode.LINE, DrawMode.RECTANGLE, etc.
    private Color currentColor;
    private boolean isDotted;
    private boolean isFilled;
    
    public DrawingPanel() {
        shapes = new Vector<>();
        currentMode = DrawMode.LINE;  // Default to line mode
        currentColor = Color.BLACK;
        currentColor = Color.BLACK;
        isDotted = false;
        isFilled = false;
        isDrawing = false;
        
        setBackground(Color.WHITE);
        
        // Add mouse listener for press and release
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleMousePressed(e);
            }
            
            @Override
            public void mouseReleased(MouseEvent e) {
                handleMouseReleased(e);
            }
        });
        
        // Add mouse motion listener for dragging
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                handleMouseDragged(e);
            }
        });
        
        
    }
    
    private void handleMousePressed(MouseEvent e) {
        isDrawing = true;
        java.awt.Point startPoint = e.getPoint();
        
        // Create appropriate shape based on currentMode
        switch (currentMode) {
            case DrawMode.LINE:
                currentShape = new Line(startPoint, startPoint, currentColor, isDotted);
                break;
            case DrawMode.RECTANGLE:
                currentShape = new Rectangle(startPoint, startPoint, currentColor, isDotted, isFilled);
                break;
            case DrawMode.OVAL:
                currentShape = new Oval(startPoint, startPoint, currentColor, isDotted, isFilled);
                break;
            case DrawMode.FREEHAND:
                currentShape = new FreeHand(startPoint, currentColor, isDotted);
                break;
            case DrawMode.ERASER:
                // Create a white rectangle to "erase" (simple approach)
                currentShape = new Rectangle(startPoint, startPoint, Color.WHITE, false, true);
               
                break;
        }
    }
    
    private void handleMouseDragged(MouseEvent e) {
       if (isDrawing && currentShape != null) {
            java.awt.Point currentPoint = e.getPoint();
            
            // For FreeHand, add points to the path
            if (currentMode == DrawMode.FREEHAND) {
                ((FreeHand) currentShape).addPoint(currentPoint);
            } else {
                // For other shapes, just update the end point
                currentShape.setEndPoint(currentPoint);
            }
            
            repaint();
        }
    }
    
    private void handleMouseReleased(MouseEvent e) {
        if (isDrawing && currentShape != null) {
            // Update the final endpoint
            java.awt.Point endPoint = e.getPoint();
            
            // For FreeHand, add the final point
            if (currentMode == DrawMode.FREEHAND) {
                ((FreeHand) currentShape).addPoint(endPoint);
            } else {
                currentShape.setEndPoint(endPoint);
            }
            
            // Add completed shape to vector
            shapes.add(currentShape);
            
            // Reset for next shape
            currentShape = null;
            isDrawing = false;
            repaint();
        }
    }
    
    
    
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        // Draw all completed shapes from the vector
        for (Shape shape : shapes) {
            shape.draw(g2d);
        }
        
        // Draw the current shape being drawn (preview)
        if (currentShape != null) {
            currentShape.draw(g2d);
        }
    }
    
    // Setters for control panel to update state
    public void setDrawMode(int mode) {
        this.currentMode = mode;
    }
    
    public void setCurrentColor(Color color) {
        this.currentColor = color;
    }
    
    public void setDotted(boolean dotted) {
        this.isDotted = dotted;
    }
    
    public void setFilled(boolean filled) {
        this.isFilled = filled;
    }
    
    public void clearAll() {
    // Clear all shapes from the vector
    shapes.clear();
    
    // Clear current shape if drawing
    currentShape = null;
    isDrawing = false;
    
    // Repaint to show empty canvas
    repaint();
}

public void undo() {
    // Remove the last shape if there are any shapes
    if (!shapes.isEmpty()) {
        shapes.remove(shapes.size() - 1);
        repaint();
    }
}
}