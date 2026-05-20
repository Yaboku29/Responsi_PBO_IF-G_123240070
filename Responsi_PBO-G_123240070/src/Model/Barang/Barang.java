/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Barang;

/**
 *
 * @author Lab Informatika
 */
public class Barang {
    private int id;
    private String nama;
    private String kategori;
    private int stok;
    private String status;
    
    public Barang(){}
    public Barang(int id,String nama,String kategori,int stok, String status){
        this.id=id;
        this.nama=nama;
        this.kategori=kategori;
        this.stok=stok;
        this.status=status;
    }
    
    public String getNama(){
        return nama;
    }
    
    public String getKategori(){
        return kategori;
    }
    
    public String getStatus(){
        return status;
    }
    
    public int getStok(){
        return stok;
    }
    public int getID(){
        return id;
    }
    public void setNama(String nama){
        this.nama=nama;
    }
    
    public void setKategori(String kategori){
        this.kategori=kategori;
    }
    public void setaStatus(String status){
        this.status=status;
    }
    public void setStok(int stok){
        this.stok=stok;
    }
    public void setID(int id){
        this.id=id;
    }
}
