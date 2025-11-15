import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class tes extends JFrame {
    private JPanel mainPanel;
    private JCheckBox pRice;
    private JCheckBox fRice;
    private JCheckBox isda;
    private JCheckBox fChicken;
    private JCheckBox humba;
    private JCheckBox inasalManok;
    private JCheckBox tinola;
    private JCheckBox utan;
    private JCheckBox water;
    private JCheckBox coke;
    private JButton orderButton;
    private JLabel totalAmount;
    private JLabel totalText;
    public tes(String title) {
        super(title);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setContentPane(mainPanel);
        this.pack();
        orderButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double total = 0;
                if(pRice.isSelected()) {
                    total+=25;
                }

                if(fRice.isSelected()) {
                    total+=49;
                }

                if(isda.isSelected()) {
                    total+=60;
                }

                if(fChicken.isSelected()) {
                    total+=45;
                }

                if(humba.isSelected()) {
                    total+=80;
                }

                if(water.isSelected()) {
                    total+=15;
                }

                if(coke.isSelected()) {
                    total+=30;
                }

                if(inasalManok.isSelected()) {
                    total+=399;
                }

                if(tinola.isSelected()) {
                    total+=75;
                }

                if(utan.isSelected()) {
                    total+=60;
                }
                String totalText = String.format("%.2f", total);
                totalAmount.setText(totalText);
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new tes("Meal Express");
        frame.setVisible(true);
        frame.setLocation(650, 220);
    }
}
