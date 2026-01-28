package Views;

import DataBase.Controllers.WizardController;
import Models.Wizard;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class WizardViewSwing extends JFrame {


    private WizardController controller;
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtName, txtAge, txtId;

    public WizardViewSwing() throws SQLException {
        controller = new WizardController();
        setTitle(" 🏰 Howarts - Gestión de magos");
        setSize(400, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel(new BorderLayout());
        add(panel);


        // tabla

        model = new DefaultTableModel(new String[]{"ID", "Nombre", "Edad"}, 0);
        table = new JTable(model);
        panel.add(table);

        // Botones

        JButton btnAdd = new JButton("➕ Agregar");
        JButton btnDelete = new JButton(" ❌ Eliminar");
        JButton btnRefresh = new JButton(" 🫧 Actualizar ");

        JPanel inputPanel = new JPanel();


        //esto son etiquetas
        panel.add(inputPanel, BorderLayout.SOUTH);
        inputPanel.add(new JLabel("ID"));
        txtId = new JTextField(5);
        inputPanel.add(txtId);

        inputPanel.add(new JLabel("Name"));
        txtName = new JTextField(10);
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Age"));
        txtAge = new JTextField(5);
        inputPanel.add(txtAge);

        inputPanel.add(btnAdd);
        inputPanel.add(btnDelete);
        inputPanel.add(btnRefresh);


        loadData();
    }

    //método para cargar los datos
    private void loadData()throws SQLException {
        model.setRowCount(0);
        List<Wizard> wizards = controller.listWizardSwing();
        if(wizards !=null){
            for(Wizard w : wizards){
                model.addRow(new Object[]{w.getId(), w.getName(), w.getAge()});
            }
        }
    }
}







