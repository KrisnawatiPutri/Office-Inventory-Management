/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import DAO.DAOUser;
import DAOInterface.IDAOUser;
import Model.TabelModelInventaris;
import Model.User;
import View.ManageUser;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.TableModel;

/**
 *
 * @author Thinkpad
 */
public class ControllerInventaris {

    public ControllerInventaris(ManageUser mngUser) {
        this.mngUser = mngUser;
        iUser = new DAOUser();

    }

    public void isiTable() {
        lstUsr = iUser.getAll();
        TabelModelInventaris tabelUsr = new TabelModelInventaris(lstUsr);
        mngUser.getTabelData().setModel((TableModel) tabelUsr);
    }

    public void insert() {
        if (!mngUser.gettxtEmail().getText().trim().isEmpty()
                && !mngUser.gettxtNama().getText().trim().isEmpty()) {
            User b = new User();
            b.setNama(mngUser.gettxtNama().getText());
            b.setMobileNumber(mngUser.gettxtMobileNumber().getText());
            b.setEmail(mngUser.gettxtEmail().getText());
            b.setPassword(mngUser.gettxtPassword().getText());
            b.setAlamat(mngUser.gettxtAlamat().getText());
            b.setStatus(mngUser.getStatusel().getSelectedItem().toString());

            iUser.insert(b);
            JOptionPane.showMessageDialog(null, "Input Berhasil");
        } else {
            JOptionPane.showMessageDialog(null, "Data tidak boleh kosong");
        }
    }

    public void reset() {
        mngUser.gettxtNama().setText("");
        mngUser.gettxtMobileNumber().setText("");
        mngUser.gettxtEmail().setText("");
        mngUser.gettxtPassword().setText("");
        mngUser.gettxtAlamat().setText("");
        mngUser.getStatusel().setSelectedItem("");

    }

    public void isiField(int row) {
        User user = lstUsr.get(row);
        mngUser.gettxtId().setText(String.valueOf(user.getId()));
        mngUser.gettxtNama().setText(user.getNama());
        mngUser.gettxtMobileNumber().setText(user.getMobileNumber());
        mngUser.gettxtEmail().setText(user.getEmail());
        mngUser.gettxtPassword().setText(user.getPassword());
        mngUser.gettxtAlamat().setText(user.getAlamat());
        mngUser.getStatusel().setSelectedItem(user.getStatus());
    }

    public void update() {
        try {
            User b = new User();
            b.setId(Integer.parseInt(mngUser.gettxtId().getText()));  // penting
            b.setNama(mngUser.gettxtNama().getText());
            b.setMobileNumber(mngUser.gettxtMobileNumber().getText());
            b.setEmail(mngUser.gettxtEmail().getText());
            b.setPassword(mngUser.gettxtPassword().getText());
            b.setAlamat(mngUser.gettxtAlamat().getText());
            b.setStatus(mngUser.getStatusel().getSelectedItem().toString());

            iUser.update(b);
            JOptionPane.showMessageDialog(null, "Update Berhasil");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID tidak valid untuk update");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Update: " + e.getMessage());
        }
    }

    public void delete() {
        User b = new User();
        iUser.delete(Integer.parseInt(mngUser.gettxtId().getText()));
        JOptionPane.showMessageDialog(null, "Delete Berhasil");
    }
    ManageUser mngUser;
    IDAOUser iUser;
    List<User> lstUsr;
}
