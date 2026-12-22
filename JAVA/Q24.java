import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

class MainFrame extends JFrame implements ActionListener {
    JPanel panel1, panel2, panel3;
    JLabel stringLabel, resultLabel;
    JTextField stringField, resultField;
    JButton countButton, resetButton, exitButton;

    MainFrame() {
        this.setTitle("Q24");
        this.setSize(400, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        panel1 = new JPanel();

        stringLabel = new JLabel("Enter String");
        stringLabel.setPreferredSize(new Dimension(100, 30));
        panel1.add(stringLabel);

        stringField = new JTextField();
        stringField.setPreferredSize(new Dimension(250, 30));
        panel1.add(stringField);

        this.add(panel1, BorderLayout.NORTH);

        panel2 = new JPanel();

        resultLabel = new JLabel("Result");
        resultLabel.setPreferredSize(new Dimension(100, 30));
        panel2.add(resultLabel);

        resultField = new JTextField();
        resultField.setEnabled(false);
        resultField.setPreferredSize(new Dimension(250, 30));

        panel2.add(resultField);
        this.add(panel2, BorderLayout.CENTER);

        panel3 = new JPanel();

        countButton = new JButton("CountVowel");
        countButton.addActionListener(this);
        panel3.add(countButton);

        resetButton = new JButton("Reset");
        resetButton.addActionListener(this);
        panel3.add(resetButton);

        exitButton = new JButton("Exit");
        exitButton.addActionListener(this);
        panel3.add(exitButton);

        this.add(panel3, BorderLayout.SOUTH);
        this.pack();
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == countButton)
            countVowel();
        else if (e.getSource() == resetButton)
            reset();
        else if (e.getSource() == exitButton)
            exit();
    }

    public void countVowel() {
        String text = stringField.getText();
        int count = countVowel(text);
        resultField.setText(Integer.toString(count));
    }

    public void reset() {
        stringField.setText("");
        resultField.setText("");
    }

    public void exit() {
        System.exit(0);
    }

    static int countVowel(String text) {
        text = text.toLowerCase();
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                count++;
        }
        return count;
    }
}

public class Q24 {
    public static void main(String[] args) {
        new MainFrame();
    }
}