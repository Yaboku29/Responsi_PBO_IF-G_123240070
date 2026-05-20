/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.User;

/**
 *
 * @author Lab Informatika
 */
public class User {
    private String username;
    private String password;
    
    public User(){}
    public User(String username,String password){
        this.password=password;
        this.username=username;
    }
    
    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }
    
    public void setUsername(String username){
        this.username=username;
    }
    public void setPassword(String password){
        this.password=password;
    }
}
