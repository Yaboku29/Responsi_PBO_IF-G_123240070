/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Supplier;
import Model.Connector;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author Lab Informatika
 */
public class SupplierDAO {
    public ArrayList<Supplier>getAll(){
        ArrayList<Supplier>list=new ArrayList<>();
        try {
            Connection conn=Connector.connect();
            String sql="select * from barang";
            PreparedStatement ps=conn.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            
            while(rs.next()){
//                System.out.println(rs.getString("username"));
                Supplier s= new Supplier(rs.getInt("id"),rs.getString("nama"),rs.getString("kontak"),rs.getString("alamat"));
                list.add(s);
                 
//                System.out.println(rs.getString("password"));
            } 
                
                
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public void insert(Supplier b){
        try {
            Connection conn=Connector.connect();
            String sql="insert into supplier(nama,kontak,alamat)VALUES (?,?,?)";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setString(1, b.getNama());
            ps.setString(2, b.getNo());
            ps.setString(3, b.getAlamat());
            
            ps.executeUpdate();
            ResultSet rs=ps.executeQuery();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
}
