/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAOInterface;

import Model.User;
import java.util.List;

/**
 *
 * @author Thinkpad
 */
public abstract class IDAOUser {
     //Untuk Read Data
    public abstract List<User> getAll();
    //insert data
    public abstract void insert(User b);
    //update data
    public abstract void update(User b);
    //delete data
    public abstract void delete(int id);
}