/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.User;

import Model.Connector;
import java.sql.*;
import com.mysql.cj.xdevapi.PreparableStatement;;

/**
 *
 * @author Lab Informatika
 */
public class UserDAO {
    public User login(String username,String password){
        try {
            Connection conn = Connector.connect();
            String sql="select * from users where username=? and password=?";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            
            ResultSet rs=ps.executeQuery();
            
            if(rs.next()){
//                System.out.println(rs.getString("username"));
                return new User(rs.getString("username"),rs.getString("password"));
                 
//                System.out.println(rs.getString("password"));
                
                
                
            }
        } catch (SQLException e) {
            System.out.println("Input Failed: "+e.getLocalizedMessage());
        }
        return null;
    }
}
