/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Barang.Barang;
import Model.Barang.BarangDAO;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import view.DataView;

/**
 *
 * @author Lab Informatika
 */
public class BarangController {
    private DataView view;
    private BarangDAO dao;
    public BarangController(DataView view){
        this.view=view;
        loadTable();
        view.btnTambah.addActionListener(e->tambah());
        view.btnKembali.addActionListener(e->kembali());
    }
    
    public void loadTable(){
        DefaultTableModel model=new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("kategori");
        model.addColumn("Stok");
        model.addColumn("Status");
        
        ArrayList<Barang>list=dao.getAll();
        for(Barang b:list){
            model.addRow(new Object[]{
                b.getID(),
                b.getNama(),b.getKategori(),b.getStok(),b.getStatus()
            });
        }
        view.table.setModel(model);
    }
    
    public void tambah(){
        String nama=JOptionPane.showInputDialog("Nama");
        String kategori=JOptionPane.showInputDialog("Kategori");
        String stok=JOptionPane.showInputDialog("Stok");
        String status=JOptionPane.showInputDialog("Status");
        
        int stok2=Integer.getInteger(stok);
        if(nama==null||kategori==null||stok==null||status==null){
            return;
        }
        
        dao.insert(new Barang(0,nama,kategori,stok2,status));
        
    }
}
