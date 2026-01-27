package Models;

import DataBase.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WandDAO {

    private static Connection conn;


    public WandDAO(){
        conn= DBConnection.getConnection();
    }
    // los metodos qeu van a la base de datos no devuelven cosas
    public static void create(Wand wand) throws SQLException{
        String sql = "INSERT INTO wand (wood, core, length) VALUES (?,?,?)";
        PreparedStatement ps = conn.prepareCall(sql); // sentencia preparada segun la documentación para que te lo lea
        ps.setString(1, wand.getWood());
        ps.setString(2, wand.getCore());
        ps.setDouble(3,wand.getLength());

        ps.executeUpdate();
        ps.close();
    }


    // un metodo que nos edvuelva la lista de casas

    public List<Wand>getAll() throws SQLException{
        List<Wand>list = new ArrayList<>();
        String sql = "SELECT * FROM wand";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()){
            list.add(new Wand((rs.getInt("id")),rs.getString("wood"),rs.getString("core"),rs.getDouble("length")));
        }
        rs.close();
        return list;
    }

    // un método qeu nos de un booleano si esta una varita asignada o no.

    public boolean isWandUsed(int wandId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM wizard WHERE wand_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, wandId);

        ResultSet rs = ps.executeQuery();
        rs.next();                  // te colocas en la primera fila
        int count = rs.getInt(1);   // lees el COUNT(*)

        rs.close();
        ps.close();

        return count > 0;
    }

    public void delete (int id) throws SQLException{
        String sql = "delete from wand where id=?";
        PreparedStatement ps = conn.prepareCall(sql); //
        ps.setInt(1,id);
        ps.executeUpdate();
        ps.close();
    }

}