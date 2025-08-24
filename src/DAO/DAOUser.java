/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DAOInterface.IDAOUser;
import Model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Thinkpad
 */
public class DAOUser extends IDAOUser {

    public DAOUser() {
        con = KoneksiDB.getCon();
    }

    @Override
    public List<User> getAll() {
        List<User> lstUsr = null;
        try {
            lstUsr = new ArrayList<User>();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(strRead);
            while (rs.next()) {
                User usr = new User();
                usr.setId(rs.getInt("id"));
                usr.setNama(rs.getString("name"));
                usr.setMobileNumber(rs.getString("mobileNumber"));
                usr.setEmail(rs.getString("email"));
                usr.setPassword(rs.getString("password"));
                usr.setAlamat(rs.getString("address"));
                usr.setStatus(rs.getString("status"));
                lstUsr.add(usr);
            }
        } catch (SQLException e) {
            System.out.println("error: " + e);
        }
        return lstUsr;
    }

    @Override
    public void insert(User b) {
        PreparedStatement statement = null;
        try {
            statement = con.prepareStatement(strInsert);
            statement.setString(1, b.getNama());
            statement.setString(2, b.getMobileNumber());
            statement.setString(3, b.getEmail());
            statement.setString(4, b.getPassword());
            statement.setString(5, b.getAlamat());
            statement.setString(6, b.getStatus());
            statement.execute();
            System.out.println("Input sukses!");
        } catch (SQLException e) {
            System.out.println("Gagal input: " + e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException ex) {
                    System.out.println("Gagal menutup statement: " + ex.getMessage());
                }
            }
        }
    }

    @Override
    public void update(User b) {
        PreparedStatement statement = null;
        try {
            statement = con.prepareStatement(strUpdate);
            statement.setString(1, b.getNama());
            statement.setString(2, b.getMobileNumber());
            statement.setString(3, b.getEmail());
            statement.setString(4, b.getPassword());
            statement.setString(5, b.getAlamat());
            statement.setString(6, b.getStatus());
            statement.setInt(7, b.getId());
            statement.execute();
            System.out.println("Update sukses!");
        } catch (SQLException e) {
            System.out.println("Gagal Update");
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException ex) {
                    System.out.println("Gagal menutup statement: " + ex.getMessage());
                }
            }
        }
    }

    @Override
    public void delete(int id) {
        PreparedStatement statement = null;
        try {
            System.out.println("Mencoba delete ID: " + id);
            statement = con.prepareStatement(strDelete);
            statement.setInt(1, id);

            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Delete sukses!");
            } else {
                System.out.println("Delete gagal: tidak ada data yang dihapus, cek ID!");
            }
        } catch (SQLException e) {
            System.out.println("Gagal Delete: " + e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException ex) {
                    System.out.println("Gagal menutup statement: " + ex.getMessage());
                }
            }
        }
    }

    Connection con;
    // SQL Query
    String strRead = "select * from appuser;";
    String strInsert = "insert into appuser(name,mobileNumber,email,password,address,status) values (?,?,?,?,?,?)";
    String strUpdate = "update appuser set name=?, mobileNumber=?, email=?, password=?, address=?, status=? where id=?";
    String strDelete = "delete from appuser where id=?";

}
