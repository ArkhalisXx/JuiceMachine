/*=================================================
 FILE: JuiceMachineGUI.java
 AUTHOR: Axel Troy A. Carabio
 DESCRIPTION: The machine  dispenses apple juice, orange
 juice, mango lassi, and fruit punch in recyclable containers.
 this program shows the costumer the choices, let the costumer 
 make the selection, shows cost of the item, accept
 money from the customer, and release the item 
 COPYRIGHT:10/12/2025
 DATE: BY: DESCRIPTION
 ==================================================*/

package LE4_1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JuiceMachineGUI extends JFrame {
    CashRegister register = new CashRegister();
    DispenserType apple = new DispenserType(10, 50);
    DispenserType orange = new DispenserType(8, 60);
    DispenserType mango = new DispenserType(5, 75);
    DispenserType fruitPunch = new DispenserType(6, 100);
    
    JLabel label1, label2, label3, label4, label5;
    JButton button1, button2, button3, button4;
    JTextArea textArea;
    
    public JuiceMachineGUI() {
        setTitle("Juice Machine");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        
        label1 = new JLabel("JUICE MACHINE");
        label1.setBounds(120, 20, 200, 30);
        label1.setFont(new Font("Arial", Font.BOLD, 18));
        add(label1);
        
        button1 = new JButton("Apple Juice - P50");
        button1.setBounds(50, 70, 300, 40);
        add(button1);
        
        button2 = new JButton("Orange Juice - P60");
        button2.setBounds(50, 120, 300, 40);
        add(button2);
        
        button3 = new JButton("Mango Lassi - P75");
        button3.setBounds(50, 170, 300, 40);
        add(button3);
        
        button4 = new JButton("Fruit Punch - P100");
        button4.setBounds(50, 220, 300, 40);
        add(button4);
        
        label5 = new JLabel("Cash in Register: P500");
        label5.setBounds(50, 280, 300, 30);
        add(label5);
        
        textArea = new JTextArea();
        textArea.setBounds(50, 320, 300, 100);
        textArea.setEditable(false);
        add(textArea);
        
        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buyJuice(apple, "Apple Juice");
            }
        });
        
        button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buyJuice(orange, "Orange Juice");
            }
        });
        
        button3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buyJuice(mango, "Mango Lassi");
            }
        });
        
        button4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buyJuice(fruitPunch, "Fruit Punch");
            }
        });
        
        setVisible(true);
    }
    
    public void buyJuice(DispenserType juice, String name) {
        if (juice.getNoOfItems() == 0) {
            textArea.setText("Out of stock!");
            return;
        }
        
        String input = JOptionPane.showInputDialog("Enter money:");
        if (input == null) return;
        
        int money = Integer.parseInt(input);
        int cost = juice.getCost();
        
        if (money >= cost) {
            register.acceptAmount(cost);
            juice.makeSale();
            int change = money - cost;
            textArea.setText("You bought " + name + "\n");
            textArea.append("Change: P" + change);
            label5.setText("Cash in Register: P" + register.getCurrentBalance());
        } else {
            textArea.setText("Not enough money!");
        }
    }
    
    public static void main(String[] args) {
        new JuiceMachineGUI();
    }
}