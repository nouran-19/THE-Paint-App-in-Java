/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.paintbrush;

import java.awt.BorderLayout;
import javax.swing.JFrame;

/**
 *
 * @author nouran
 */


public class PaintBrush extends JFrame {
    
    private final DrawingPanel drawingPanel;
    private final ControlPanel controlPanel;
    
    public PaintBrush() {
        setTitle("Paint Brush Application");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Create the drawing canvas (main area)
        drawingPanel = new DrawingPanel();
        
        // Create the control panel with buttons (pass drawingPanel to it)
        controlPanel = new ControlPanel(drawingPanel);
        
        // Add panels to frame
        getContentPane().add(controlPanel, BorderLayout.NORTH);  // Buttons at top
        getContentPane().add(drawingPanel, BorderLayout.CENTER); // Canvas in center
        
        setVisible(true);
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        new PaintBrush();
    }
    
}
