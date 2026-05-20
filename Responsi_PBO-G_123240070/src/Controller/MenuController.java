/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import view.*;

/**
 *
 * @author Lab Informatika
 */
public class MenuController {
    private MenuView view;
    public MenuController(MenuView view){
        this.view=view;
        view.btnLogout.addActionListener(e->logout());
        view.btnBarang.addActionListener(e->bukaBarang());
        view.btnSupplier.addActionListener(e->bukaSupplier());
    }
    
    public void logout(){
        LoginView login = new LoginView();
        new LoginController(login);
        
        login.setVisible(true);
        view.dispose();
    }
    
    public void bukaBarang(){
        String kolom[]={"id","nama","kategori","stok","status"};
        DataView barangView=new DataView("Barang",kolom);
        barangView.setVisible(true);
        view.dispose();
        
    }
    
    public void bukaSupplier(){
        String kolom[]={"id","nama","kontak","alamat"};
        DataView supplierView=new DataView("Supplier",kolom);
        supplierView.setVisible(true);
        view.dispose();
        
    }
}
