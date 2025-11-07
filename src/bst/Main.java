package bst;

import bst.gui.CustomPanel;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        BST bst = new BST();
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

//        System.out.print("Inorder Traversal before deletion: ");
//        bst.inOrder(bst.root);
//        System.out.println();
//
//        bst.delete(20);
//        System.out.print("Inorder Traversal after deleting 20: ");
//        bst.inOrder(bst.root);
//        System.out.println();
//
//        bst.delete(30);
//        System.out.print("Inorder Traversal after deleting 30: ");
//        bst.inOrder(bst.root);
//        System.out.println();
//
//        bst.delete(50);
//        System.out.print("Inorder Traversal after deleting 50: ");
//        bst.inOrder(bst.root);
//        System.out.println();
//
//        System.out.println("Search for 60: " + bst.search(60));

        JFrame frame = new JFrame("BST Visualization");
        JPanel mainPanel = new CustomPanel(bst);

        JTextField inputField = new JTextField(5);

        JButton insertButton = new JButton("Insert");
        JButton deleteButton = new JButton("Delete");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(new JLabel("Enter a number: "));
        bottomPanel.add(inputField);
        bottomPanel.add(insertButton);
        bottomPanel.add(deleteButton);

        //main Frame settings

        frame.setLayout(new BorderLayout());
        frame.add(mainPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        insertButton.addActionListener(e->{
            try {
                int value = Integer.parseInt(inputField.getText());
                bst.insert(value);
                inputField.setText("");
                mainPanel.repaint();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid integer.");
            }
        });

        deleteButton.addActionListener(e->{
            try {
                int value = Integer.parseInt(inputField.getText());
                bst.delete(value);
                inputField.setText("");
                mainPanel.repaint();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid integer.");
            }
        });

    }
}
