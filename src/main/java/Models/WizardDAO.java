package Models;

import DataBase.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WizardDAO {

    private Connection conn;

    public WizardDAO() {
        conn = DBConnection.getConnection();
    }

    // CREATE
    public void create(Wizard wizard) throws SQLException {
        String sql = "INSERT INTO wizard (name, age, house_id, wand_id) VALUES (?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, wizard.getName());
        ps.setInt(2, wizard.getAge());
        ps.setInt(3, wizard.getHouseId());
        ps.setInt(4, wizard.getWandId());
        ps.executeUpdate();
        ps.close();
    }

    // READ
    public List<Wizard> getAll() throws SQLException {
        List<Wizard> list = new ArrayList<>();
        String sql = "SELECT * FROM wizard";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Wizard w = new Wizard();
            w.setId(rs.getInt("id"));
            w.setName(rs.getString("name"));
            w.setAge(rs.getInt("age"));
            w.setHouseId(rs.getInt("house_id"));
            w.setWandId(rs.getInt("wand_id"));
            list.add(w);
        }

        rs.close();
        st.close();
        return list;
    }

    // DELETE
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM wizard WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    // UPDATE
    public void update(Wizard wizard) throws SQLException {
        String sql = "UPDATE wizard SET name=?, age=?, house_id=?, wand_id=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, wizard.getName());
        ps.setInt(2, wizard.getAge());
        ps.setInt(3, wizard.getHouseId());
        ps.setInt(4, wizard.getWandId());
        ps.setInt(5, wizard.getId());
        ps.executeUpdate();
        ps.close();
    }

    public void updateForSwing(Wizard wizard) throws SQLException {
        String sql = "UPDATE wizard SET name=?, age=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, wizard.getName());
        ps.setInt(2, wizard.getAge());
        ps.setInt(3, wizard.getId());

        ps.executeUpdate();
        ps.close();
    }




    // create2 para que swing lo coja

    public void createConSwing(Wizard wizard) throws SQLException {
        String sql = "INSERT INTO wizard (name, age) VALUES (?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, wizard.getName());
        ps.setInt(2, wizard.getAge());
        ps.executeUpdate();
        ps.close();
    }

}
