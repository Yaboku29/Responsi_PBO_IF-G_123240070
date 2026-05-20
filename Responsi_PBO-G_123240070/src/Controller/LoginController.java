/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.User.User;
import Model.User.UserDAO;
import javax.swing.JOptionPane;
import view.*;

/**
 *[C@10da04ec
 * @author Lab Informatika
 */
public class LoginController {
    private LoginView view;
    private UserDAO dao;
    public LoginController(LoginView view){
        this.view=view;
        dao=new UserDAO();
        view.btnLogin.addActionListener(e->login());
    }
    
    private void login(){
        String username=view.fUsername.getText();
        String password=view.fPassword.getText();
        
        if(username.isEmpty()||password.isEmpty()){
            JOptionPane.showMessageDialog(view, "Field tidak boleh kosong");
            return;
        }
//        String pw=password.toString();
       
        User user=dao.login(username, password);
        if(user!=null){
            MenuView menu=new MenuView(user.getUsername());
            new MenuController(menu);
            menu.setVisible(true);
            view.dispose();
        }
        else{
            JOptionPane.showMessageDialog(view, "Username atau Password salah");
        }
    }
}
