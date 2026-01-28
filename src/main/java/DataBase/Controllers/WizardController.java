package DataBase.Controllers;

import Models.Wand;
import Models.Wizard;
import Models.WizardDAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class WizardController {

    private WizardDAO wizardDAO;

    public WizardController() {
        wizardDAO = new WizardDAO();
    }
    //método de añadir magos:

    public void addWizard(String name, int age, int house_id, int wand_id) {
        // comprobar permisos
        // comprobar parámetros ( verificación en servidor)
        //transacciones
        try {
            Wizard wizard = new Wizard(name, age, house_id, wand_id);
            wizardDAO.create(wizard);
            System.out.println("Mago creado mágicamente");
        } catch (SQLException e) {
            System.out.println("NO! Error al agregar mago" + e.getMessage());
        }
    }


    //listar magos pero en la consola, para cotillear

    public void listWizard() {
        try {
            List<Wizard> wizards = wizardDAO.getAll();
            if (wizards.isEmpty()) {
                System.out.println("⚠\uFE0F No hay Magos!!!");
            } else {
                for (Wizard w : wizards) {
                    System.out.println(w);
                }

            }

        } catch (SQLException e) {
            System.out.println("ERROR AL LISTAS LOS MAGOS " + e.getMessage());
        }
    }

    //listar magos en swing:
    public List<Wizard> listWizardSwing() throws SQLException {
        List<Wizard> wizards = wizardDAO.getAll();
        return wizards;
    }


    //metodo updatear magos
    public void updateWizard(int id, String name, int age, int house_id, int wand_id) {
        try {

            Wizard wizard = new Wizard(name, age, house_id, wand_id);
            wizard.setId(id);
            wizardDAO.update(wizard);
            System.out.println("Mago actualizado con éxito");

        } catch (SQLException e) {
            System.out.println("Erro al actuaclizar mago  " + e.getMessage());
        }
    }
    // metodo update en swing
    public void updateWizard(int id, String name, int age) {
        try {

            Wizard wizard = new Wizard(name, age);
            wizard.setId(id);
            wizardDAO.updateForSwing(wizard);
            System.out.println("Mago actualizado con éxito");

        } catch (SQLException e) {
            System.out.println("Erro al actuaclizar mago  " + e.getMessage());
        }
    }

    //método borrar magos
    public void deleteWizard(int id) {
        try {
            wizardDAO.delete(id);
            System.out.println("Mago eliminado 🧻🗑️🚽" +
                    "");
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar mago:" + e.getMessage());
        }
    }

    public void addWizard(String name, int age) {
        try {
            wizardDAO.createConSwing(new Wizard(name, age));
            System.out.println(" Mago agregado ");
        } catch (SQLException e) {
            System.out.println("Erro al añadir el mago");
        }


    }

}

