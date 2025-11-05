package imcs.kubementor.app.model;

public class ProdukKategori {
    String id, kategori, sub_kategori;

    public ProdukKategori() {
    }

    public ProdukKategori(String id, String kategori) {
        this.id = id;
        this.kategori = kategori;
    }

    public ProdukKategori(String id, String kategori, String sub_kategori) {
        this.id = id;
        this.kategori = kategori;
        this.sub_kategori = sub_kategori;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String getSub_kategori() {
        return sub_kategori;
    }

    public void setSub_kategori(String sub_kategori) {
        this.sub_kategori = sub_kategori;
    }
}
