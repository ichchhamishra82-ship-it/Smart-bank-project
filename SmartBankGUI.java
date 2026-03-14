import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SmartBankGUI {

    static int balance = 10000;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Smart Bank Login");

        frame.setSize(300,200);
        frame.setLayout(new GridLayout(3,2));

        JLabel userLabel = new JLabel("Username");
        JTextField userField = new JTextField();

        JLabel passLabel = new JLabel("Password");
        JPasswordField passField = new JPasswordField();

        JButton loginBtn = new JButton("Login");

        frame.add(userLabel);
        frame.add(userField);
        frame.add(passLabel);
        frame.add(passField);
        frame.add(new JLabel(""));
        frame.add(loginBtn);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        loginBtn.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e){

                String user = userField.getText();
                String pass = new String(passField.getPassword());

                if(user.equals("admin") && pass.equals("1234")){

                    JFrame dash = new JFrame("Dashboard");

                    dash.setSize(300,200);
                    dash.setLayout(new FlowLayout());

                    JLabel balanceLabel = new JLabel("Balance: ₹"+balance);

                    JButton payBtn = new JButton("Pay ₹500");

                    dash.add(balanceLabel);
                    dash.add(payBtn);

                    dash.setVisible(true);

                    payBtn.addActionListener(new ActionListener(){

                        public void actionPerformed(ActionEvent e){

                            balance -= 500;

                            balanceLabel.setText("Balance: ₹"+balance);

                            JOptionPane.showMessageDialog(null,"Payment Successful");

                        }

                    });

                }

                else{

                    JOptionPane.showMessageDialog(null,"Login Failed");

                }

            }

        });

    }
}