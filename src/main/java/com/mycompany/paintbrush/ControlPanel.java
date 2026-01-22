/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.paintbrush;

/**
 *
 * @author nouran
 */
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import java.awt.Color;
import java.awt.FlowLayout;

public class ControlPanel extends JPanel {
    private final DrawingPanel drawingPanel;
    
    // Buttons
    private JButton clearBtn;
    private JButton undoBtn;
    private JButton lineBtn;
    private JButton rectBtn;
    private JButton ovalBtn;
    private JButton freeHandBtn;
    private JButton eraserBtn;
    private JButton redBtn;
    private JButton greenBtn;
    private JButton blueBtn;
    private JButton blackBtn;
    
    // Checkboxes
    private JCheckBox dottedCheckBox;
    private JCheckBox filledCheckBox;
    
    public ControlPanel(DrawingPanel drawingPanel) {
        this.drawingPanel = drawingPanel;
        setLayout(new FlowLayout(FlowLayout.LEFT));
        
        initializeButtons();
        addActionListeners();
        addComponentsToPanel();
        
        // Set initial checkbox states (Line is default mode)
        updateCheckboxStates(DrawMode.LINE);
    }
    
    private void initializeButtons() {
        // Function buttons
        clearBtn = new JButton("Clear");
        undoBtn = new JButton("Undo");
        
        // Shape buttons
        lineBtn = new JButton("Line");
        rectBtn = new JButton("Rectangle");
        ovalBtn = new JButton("Oval");
        freeHandBtn = new JButton("Pencil");
        eraserBtn = new JButton("Eraser");
        
        // Color buttons
        blackBtn = new JButton("Black");
        blackBtn.setBackground(Color.BLACK);
        blackBtn.setForeground(Color.WHITE);
        
        redBtn = new JButton("Red");
        redBtn.setBackground(Color.RED);
        redBtn.setForeground(Color.WHITE);
        
        greenBtn = new JButton("Green");
        greenBtn.setBackground(Color.GREEN);
        greenBtn.setForeground(Color.BLACK);
        
        blueBtn = new JButton("Blue");
        blueBtn.setBackground(Color.BLUE);
        blueBtn.setForeground(Color.WHITE);
        
        // Checkboxes
        dottedCheckBox = new JCheckBox("Dotted");
        filledCheckBox = new JCheckBox("Filled");
    }
    
    
    
private void addActionListeners() {
    // Clear button
    clearBtn.addActionListener(e -> drawingPanel.clearAll());
    
    // Undo button
    undoBtn.addActionListener(e -> drawingPanel.undo());
    
    // Shape mode buttons
    lineBtn.addActionListener(e -> {
        drawingPanel.setDrawMode(DrawMode.LINE);
        updateCheckboxStates(DrawMode.LINE);
    });
    
    rectBtn.addActionListener(e -> {
        drawingPanel.setDrawMode(DrawMode.RECTANGLE);
        updateCheckboxStates(DrawMode.RECTANGLE);
    });
    
    ovalBtn.addActionListener(e -> {
        drawingPanel.setDrawMode(DrawMode.OVAL);
        updateCheckboxStates(DrawMode.OVAL);
    });
    
    freeHandBtn.addActionListener(e -> {
        drawingPanel.setDrawMode(DrawMode.FREEHAND);
        updateCheckboxStates(DrawMode.FREEHAND);
    });
    
    eraserBtn.addActionListener(e -> {
        drawingPanel.setDrawMode(DrawMode.ERASER);
        updateCheckboxStates(DrawMode.ERASER);
    });
    
    // Color buttons
    blackBtn.addActionListener(e -> drawingPanel.setCurrentColor(Color.BLACK));
    redBtn.addActionListener(e -> drawingPanel.setCurrentColor(Color.RED));
    greenBtn.addActionListener(e -> drawingPanel.setCurrentColor(Color.GREEN));
    blueBtn.addActionListener(e -> drawingPanel.setCurrentColor(Color.BLUE));
    
    // Checkboxes - MUTUALLY EXCLUSIVE
    dottedCheckBox.addItemListener(e -> {
        if (dottedCheckBox.isSelected()) {
            // If dotted is checked, uncheck filled
            filledCheckBox.setSelected(false);
            drawingPanel.setFilled(false);
        }
        drawingPanel.setDotted(dottedCheckBox.isSelected());
    });
    
    filledCheckBox.addItemListener(e -> {
        if (filledCheckBox.isSelected()) {
            // If filled is checked, uncheck dotted
            dottedCheckBox.setSelected(false);
            drawingPanel.setDotted(false);
        }
        drawingPanel.setFilled(filledCheckBox.isSelected());
    });
}
    
    private void addComponentsToPanel() {
        // Add function buttons
        add(clearBtn);
        add(undoBtn);
        
        // Add shape buttons
        add(lineBtn);
        add(rectBtn);
        add(ovalBtn);
        add(freeHandBtn);
        add(eraserBtn);
        
        // Add checkboxes
        add(dottedCheckBox);
        add(filledCheckBox);
        
        // Add color buttons
        add(blackBtn);
        add(redBtn);
        add(greenBtn);
        add(blueBtn);
    }
    
    private void updateCheckboxStates(int mode) {
    switch (mode) {
        case DrawMode.LINE:
        case DrawMode.FREEHAND:
            // Line and Pencil: Only dotted option available
            dottedCheckBox.setEnabled(true);
            filledCheckBox.setEnabled(false);
            filledCheckBox.setSelected(false);
            drawingPanel.setFilled(false);
            break;
            
        case DrawMode.ERASER:
            // Eraser: Neither option available
            dottedCheckBox.setEnabled(false);
            dottedCheckBox.setSelected(false);
            filledCheckBox.setEnabled(false);
            filledCheckBox.setSelected(false);
            drawingPanel.setDotted(false);
            drawingPanel.setFilled(false);
            break;
            
        case DrawMode.RECTANGLE:
        case DrawMode.OVAL:
            // Rectangle and Oval: Both options available (but mutually exclusive)
            dottedCheckBox.setEnabled(true);
            filledCheckBox.setEnabled(true);
            break;
    }
}
}