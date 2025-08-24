/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.List;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author Thinkpad
 */
public class TabelModelInventaris extends AbstractTableModel {

   public TabelModelInventaris(List<User> lstUsr){
        this.lstUsr = lstUsr;
    }
    @Override
    public int getRowCount() {
        return (this.lstUsr != null) ? this.lstUsr.size() : 0;
        
    }

    @Override
    public int getColumnCount() {
        return 7;
    }
    
    @Override
    public String getColumnName(int column)
    {
        switch(column)
        {
            case 0:
                return "ID";
            case 1:
                return "Nama";
            case 2:
                return "MobileNumber";
            case 3:
                return "Email";
            case 4:
                return "Password";
            case 5:
                return "Alamat";
            case 6:
                return "Status";    
            default:
                return null;
        }
    }
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch(columnIndex)
        {
            case 0:
                return lstUsr.get(rowIndex).getId();
            case 1:
                return lstUsr.get(rowIndex).getNama();
            case 2:
                return lstUsr.get(rowIndex).getMobileNumber();
            case 3:
                return lstUsr.get(rowIndex).getEmail();
            case 4:
                return lstUsr.get(rowIndex).getPassword();
            case 5:
                return lstUsr.get(rowIndex).getAlamat();
            case 6:
               return lstUsr.get(rowIndex).getStatus(); 
            default:
                return null;
        }
    }
    
    List<User> lstUsr ;
}
