import javax.swing.*;
import javax.swing.border.LineBorder;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class COMP2800Lab2MatthewSeguin {
    public static void main(String[] args) {
        //create an array containing all symbols needed
        String[][] symbols = { { "Rad", "Deg", "x!", "(", ")", "%", "AC" },
                { "Inv", "sin", "ln", "7", "8", "9", "/" },
                { "PI", "cos", "log", "4", "5", "6", "x" },
                { "E", "tan", "root", "1", "2", "3", "-" },
                { "Ans", "EXP", "Pow", "0", ".", "=", "+" }
        };

        //create frame and center it
        JFrame window = new JFrame("Calculator");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(1000, 500);
        window.setLocationRelativeTo(null);

        //create a flow layout for the buttons
        JPanel layout = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 25));
        JButton[][] buttons = new JButton[5][7];
        //create display that will show the error message
        JLabel display = new JLabel();
        display.setPreferredSize(new Dimension(895, 60));
        display.setBorder(new LineBorder(Color.DARK_GRAY));
        display.setHorizontalAlignment(SwingConstants.LEFT);
        display.setFont(new Font("Times New Roman", Font.PLAIN, 35));
        layout.add(display);

        //using array of symbols and array of buttons, create all the buttons using for loops
        for (int i = 0; i < 5; i++) {
            for (int x = 0; x < 7; x++) {
                buttons[i][x] = new JButton(symbols[i][x]);
                buttons[i][x].setPreferredSize(new Dimension(110, 45));
                buttons[i][x].setBackground(Color.LIGHT_GRAY);
                buttons[i][x].setFont(new Font("Times New Roman", Font.PLAIN, 20));
                //create an actionlistener to display error when a button is pressed
                buttons[i][x].addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                       display.setText("Error");
                    }
                });
                layout.add(buttons[i][x]);
            }
        }

        //make the frame visible
        window.add(layout);
        window.setVisible(true);
    }
}
