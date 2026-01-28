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
    private JTextField txtName, txtAge, txtId, txtWand, txtHouse;

    public WizardViewSwing() throws SQLException {
        controller = new WizardController();
        setTitle(" 🏰 Howarts - Gestión de magos");
        setSize(1000, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel(new BorderLayout());
        add(panel);


        // tabla

        model = new DefaultTableModel(new String[]{"ID", "Nombre", "Edad"}, 0);
        table = new JTable(model);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        // Botones

        JButton btnAdd = new JButton("➕ Agregar");
        JButton btnDelete = new JButton(" ❌ Eliminar");
        JButton btnRefresh = new JButton(" 🫧 Actualizar ");
        JButton btnEdit = new JButton("  🧻 Editar ");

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
        inputPanel.add(btnEdit);

        btnAdd.addActionListener(e ->{
            String name = txtName.getText().trim();
            int age = Integer.parseInt(txtAge.getText().trim());
            controller.addWizard(name,age);
            loadData();
        });
        btnDelete.addActionListener(e ->{
            int id = Integer.parseInt(txtId.getText().trim());
            controller.deleteWizard(id);
            loadData();
        });

        btnRefresh.addActionListener(e ->{
            loadData();
        });
        btnEdit.addActionListener(e ->{
            String name = txtName.getText().trim();
            int age = Integer.parseInt(txtAge.getText().trim());
            int id = Integer.parseInt(txtId.getText().trim());
            controller.updateWizard(id,name,age);
            loadData();
        });

        loadData();
    }

    //método para cargar los datos
    private void loadData() {
        model.setRowCount(0);
        try {
            List<Wizard> wizards = controller.listWizardSwing();
            for (Wizard w : wizards) {
                model.addRow(new Object[]{w.getId(), w.getName(), w.getAge()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error cargando datos: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}







