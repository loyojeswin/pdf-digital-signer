package com.pdfsigner.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.pdfsigner.config.AppProperties;
import com.pdfsigner.config.UiProperties;
import com.pdfsigner.model.SigningOptions;
import com.pdfsigner.service.PdfSigningService;

import jakarta.annotation.PostConstruct;

@Component
public class PDFSignerFrame extends JFrame {
    
    @Autowired
    private AppProperties appProperties;
    
    @Autowired
    private UiProperties uiProperties;
    
    @Autowired
    private PdfSigningService pdfSigningService;
    
    // UI Components
    private JButton selectPdfButton;
    private JButton selectSignatureButton;
    private JButton signButton;
    private JTextField pdfPathField;
    private JTextField signaturePathField;
    private JComboBox<String> positionComboBox;
    private JSlider opacitySlider;
    private JRadioButton firstPageRadio;
    private JRadioButton lastPageRadio;
    private JRadioButton allPagesRadio;
    
    @PostConstruct
    public void initializeAfterInjection() {
        initializeUI();
        setupEventListeners();
        applyConfiguration();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Main panel with padding
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // File selection panel
        JPanel filePanel = new JPanel(new GridBagLayout());
        filePanel.setBorder(BorderFactory.createTitledBorder("File Selection"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // PDF Selection
        gbc.gridx = 0; gbc.gridy = 0;
        filePanel.add(new JLabel("PDF File:"), gbc);
        
        pdfPathField = new JTextField(30);
        pdfPathField.setEditable(false);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        filePanel.add(pdfPathField, gbc);
        
        selectPdfButton = new JButton("Browse...");
        gbc.gridx = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0.0;
        filePanel.add(selectPdfButton, gbc);
        
        // Signature Selection
        gbc.gridx = 0; gbc.gridy = 1;
        filePanel.add(new JLabel("Signature Image:"), gbc);
        
        signaturePathField = new JTextField(30);
        signaturePathField.setEditable(false);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        filePanel.add(signaturePathField, gbc);
        
        selectSignatureButton = new JButton("Browse...");
        gbc.gridx = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0.0;
        filePanel.add(selectSignatureButton, gbc);
        
        // Options Panel
        JPanel optionsPanel = new JPanel(new GridBagLayout());
        optionsPanel.setBorder(BorderFactory.createTitledBorder("Signing Options"));
        
        // Page Selection
        JPanel pagePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pagePanel.setBorder(BorderFactory.createTitledBorder("Page to Sign"));
        
        ButtonGroup pageGroup = new ButtonGroup();
        firstPageRadio = new JRadioButton("First Page");
        lastPageRadio = new JRadioButton("Last Page");
        allPagesRadio = new JRadioButton("All Pages");
        
        pageGroup.add(firstPageRadio);
        pageGroup.add(lastPageRadio);
        pageGroup.add(allPagesRadio);
        
        pagePanel.add(firstPageRadio);
        pagePanel.add(lastPageRadio);
        pagePanel.add(allPagesRadio);
        
        // Position and Opacity
        JPanel positionPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        
        positionPanel.add(new JLabel("Position:"));
        positionComboBox = new JComboBox<>(new String[]{"Top Left", "Top Right", "Bottom Left", "Bottom Right"});
        positionPanel.add(positionComboBox);
        
        positionPanel.add(new JLabel("Opacity:"));
        opacitySlider = new JSlider(0, 100, 100);
        positionPanel.add(opacitySlider);
        
        // Add components to options panel
        gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        optionsPanel.add(pagePanel, gbc);
        
        gbc.gridy = 1;
        gbc.insets = new Insets(10, 0, 0, 0);
        optionsPanel.add(positionPanel, gbc);
        
        // Sign button
        signButton = new JButton("Sign PDF");
        signButton.setPreferredSize(new Dimension(200, 40));
        
        // Add components to main panel
        mainPanel.add(filePanel, BorderLayout.NORTH);
        mainPanel.add(optionsPanel, BorderLayout.CENTER);
        mainPanel.add(signButton, BorderLayout.SOUTH);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Set minimum size
        setMinimumSize(new Dimension(600, 400));
    }
    
    private void setupEventListeners() {
        selectPdfButton.addActionListener(this::selectPdfFile);
        selectSignatureButton.addActionListener(this::selectSignatureFile);
        signButton.addActionListener(this::signPdf);
    }
    
    private void selectPdfFile(ActionEvent e) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
            @Override
            public boolean accept(File f) {
                return f.isDirectory() || f.getName().toLowerCase().endsWith(".pdf");
            }
            
            @Override
            public String getDescription() {
                return "PDF Files (*.pdf)";
            }
        });
        
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            pdfPathField.setText(selectedFile.getAbsolutePath());
        }
    }
    
    private void selectSignatureFile(ActionEvent e) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
            @Override
            public boolean accept(File f) {
                String name = f.getName().toLowerCase();
                return f.isDirectory() || name.endsWith(".png") || name.endsWith(".jpg") || name.endsWith(".jpeg");
            }
            
            @Override
            public String getDescription() {
                return "Image Files (*.png, *.jpg, *.jpeg)";
            }
        });
        
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            signaturePathField.setText(selectedFile.getAbsolutePath());
        }
    }
    
    private void signPdf(ActionEvent e) {
        // TODO: Implement PDF signing logic
        JOptionPane.showMessageDialog(this, "PDF signing functionality will be implemented here.",
                "Coming Soon", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void applyConfiguration() {
        // Apply window settings
        setTitle(appProperties.getWindow().getTitle());
        setSize(appProperties.getWindow().getWidth(), appProperties.getWindow().getHeight());
        setResizable(appProperties.getWindow().isResizable());
        
        if (appProperties.getWindow().isCenterOnScreen()) {
            setLocationRelativeTo(null);
        }
        
        // Apply UI settings
        if (uiProperties.isShowTooltips()) {
            ToolTipManager.sharedInstance().setEnabled(true);
        }
        
        // Set default signing options
        SigningOptions defaults = pdfSigningService.getDefaultSigningOptions();
        opacitySlider.setValue(defaults.getOpacity());
        positionComboBox.setSelectedItem(defaults.getPosition());
        
        // Set radio button based on default page option
        switch (defaults.getPageOption()) {
            case FIRST_PAGE -> firstPageRadio.setSelected(true);
            case LAST_PAGE -> lastPageRadio.setSelected(true);
            case ALL_PAGES -> allPagesRadio.setSelected(true);
        }
    }
}