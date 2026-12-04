import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class EquipmentController {
    private EquipmentGUI view;
    private EquipmentModel model;
    
        public EquipmentController(EquipmentGUI view){
            this.view = view;
            this.model=new EquipmentModel();
            
            
        }
    private class ShowAllEquipments implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e){
            ArrayList<Customer> Equipment = EquipmentModel.getAllEquipment();
            
        }

    }
}
