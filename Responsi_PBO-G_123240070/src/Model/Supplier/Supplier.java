/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Supplier;

/**
 *
 * @author Lab Informatika
 */
public class Supplier {
    private int id;
    private String nama;
    private String noTLP;
    private String alamat;
    
    public Supplier(){}
    public Supplier(int id,String nama,String noTLP,String alamat){
        this.id=id;
        this.nama=nama;
        this.noTLP=noTLP;
        this.alamat=alamat;
    }
    public int getID(){
        return id;
    }
    
    public String getNama(){
        return nama;
    }
    
    public String getNo(){
        return noTLP;
    }
    
    public String getAlamat(){
        return alamat;
    }
    
    public void setNama(String nama){
        this.nama=nama;
    }
    
    public void setNo(String No){
        this.noTLP=No;
    }
    public void setaAlamat(String alamat){
        this.alamat=alamat;
    }
    public void setID(int id){
        this.id=id;
    }
}
