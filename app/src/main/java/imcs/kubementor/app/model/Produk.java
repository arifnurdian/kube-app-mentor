package imcs.kubementor.app.model;

import java.util.ArrayList;
import java.util.List;

public class Produk {
    String id_produk, nama_produk, foto, kategori, harga, deskripsi, stock, whatsapp, bukalapak, shopee, tokopedia, url;
    ArrayList<String> foto_produk, file_foto;

    public Produk() {
    }

    public Produk(String id_produk, String nama_produk, String foto, String kategori, String harga, String deskripsi, String stock, String whatsapp, String bukalapak, String shopee, String tokopedia, ArrayList<String> foto_produk) {
        this.id_produk = id_produk;
        this.nama_produk = nama_produk;
        this.foto = foto;
        this.kategori = kategori;
        this.harga = harga;
        this.deskripsi = deskripsi;
        this.stock = stock;
        this.whatsapp = whatsapp;
        this.bukalapak = bukalapak;
        this.shopee = shopee;
        this.tokopedia = tokopedia;
        this.foto_produk = foto_produk;
    }

    public Produk(String id_produk, String nama_produk, String foto, String kategori, String harga) {
        this.id_produk = id_produk;
        this.nama_produk = nama_produk;
        this.foto = foto;
        this.kategori = kategori;
        this.harga = harga;
    }

    public Produk(String id_produk, String nama_produk, String foto) {
        this.id_produk = id_produk;
        this.nama_produk = nama_produk;
        this.foto = foto;
    }

    public String getId_produk() {
        return id_produk;
    }

    public void setId_produk(String id_produk) {
        this.id_produk = id_produk;
    }

    public String getNama_produk() {
        return nama_produk;
    }

    public void setNama_produk(String nama_produk) {
        this.nama_produk = nama_produk;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String getHarga() {
        return harga;
    }

    public void setHarga(String harga) {
        this.harga = harga;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getStock() {
        return stock;
    }

    public void setStock(String stock) {
        this.stock = stock;
    }

    public String getWhatsapp() {
        return whatsapp;
    }

    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }

    public String getBukalapak() {
        return bukalapak;
    }

    public void setBukalapak(String bukalapak) {
        this.bukalapak = bukalapak;
    }

    public String getShopee() {
        return shopee;
    }

    public void setShopee(String shopee) {
        this.shopee = shopee;
    }

    public String getTokopedia() {
        return tokopedia;
    }

    public void setTokopedia(String tokopedia) {
        this.tokopedia = tokopedia;
    }

    public ArrayList<String> getFoto_produk() {
        return foto_produk;
    }

    public void setFoto_produk(ArrayList<String> foto_produk) {
        this.foto_produk = foto_produk;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public ArrayList<String> getFile_foto() {
        return file_foto;
    }

    public void setFile_foto(ArrayList<String> file_foto) {
        this.file_foto = file_foto;
    }
}
