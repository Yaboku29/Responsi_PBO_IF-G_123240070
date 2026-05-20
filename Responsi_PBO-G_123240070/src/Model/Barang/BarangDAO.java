/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Barang;

import Model.Connector;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author Lab Informatika
 */
public class BarangDAO {
    public ArrayList<Barang>getAll(){
        ArrayList<Barang>list=new ArrayList<>();
        try {
            Connection conn=Connector.connect();
            String sql="select * from barang";
            PreparedStatement ps=conn.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            
            while(rs.next()){
//                System.out.println(rs.getString("username"));
                Barang b= new Barang(rs.getInt("id"),rs.getString("nama"),rs.getString("kategori"),rs.getInt("stok"),rs.getString("status"));
                list.add(b);
                 
//                System.out.println(rs.getString("password"));
            } 
                
                
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public void insert(Barang b){
        try {
            Connection conn=Connector.connect();
            String sql="insert into barang(nama,kategori,stok,status)VALUES (?,?,?,?)";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setString(1, b.getNama());
            ps.setString(2, b.getKategori());
            ps.setInt(3, b.getStok());
            if(b.getStok()>0){
                ps.setString(4,"Tersedia" );
            }
            else{
                ps.setString(4,"Habis" );
            }
            ps.executeUpdate();
            ResultSet rs=ps.executeQuery();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
}
