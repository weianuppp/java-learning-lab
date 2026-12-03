import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdditionCalculatorDemo {
    public static void main(String[] args) {
        new AdditionCalculatorFrame();
    }
}

class AdditionCalculatorFrame extends JFrame implements ActionListener {
    private final JButton equalButton;
    private final JTextField firstOperandField;
    private final JTextField secondOperandField;
    private final JTextField resultField;
    private final JLabel plusLabel;

    public AdditionCalculatorFrame() {
        setLayout(new FlowLayout());
        setSize(300, 80);
        setTitle("加法计算器");

        double screenWidth = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
        double screenHeight = Toolkit.getDefaultToolkit().getScreenSize().getHeight();
        setLocation((int) screenWidth / 2 - 150, (int) screenHeight / 2 - 40);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        equalButton = new JButton("=");
        firstOperandField = new JTextField(4);
        plusLabel = new JLabel("+");
        secondOperandField = new JTextField(4);
        resultField = new JTextField(4);
        resultField.setEditable(false);

        add(firstOperandField);
        add(plusLabel);
        add(secondOperandField);
        add(equalButton);
        add(resultField);

        equalButton.addActionListener(this);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        if (event.getSource() != equalButton) {
            return;
        }

        double firstOperand = Double.parseDouble(firstOperandField.getText());
        double secondOperand = Double.parseDouble(secondOperandField.getText());
        double sum = firstOperand + secondOperand;
        resultField.setText(String.valueOf(sum));
    }
}
