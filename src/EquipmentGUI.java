import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class EquipmentGUI {
    private JFrame jFrame;
    private JPanel buttonPanel;
    private JButton ShowEquipmentButton;
    public EquipmentGUI(){
        jFrame = new JFrame();
        buttonPanel = new JPanel();
        ShowEquipmentButton = new JButton("Show Equipments");

    }

    public void initializeUI(){
        buttonPanel.add(ShowEquipmentButton);
        jFrame.setLayout(new BorderLayout());
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.pack();
        jFrame.setVisible(true);

    }

    public void addActionListenerShowEquipmentButton (ActionListener listener){
        ShowEquipmentButton.addActionListener(listener);

    }

}
