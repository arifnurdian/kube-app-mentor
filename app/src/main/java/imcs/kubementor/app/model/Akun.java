package imcs.kubementor.app.model;

public class Akun {
    String id_akun, nama_akun, deskripsi,jenis;

    public Akun() {
    }

    public Akun(String id_akun, String nama_akun, String deskripsi, String jenis) {
        this.id_akun = id_akun;
        this.nama_akun = nama_akun;
        this.deskripsi = deskripsi;
        this.jenis = jenis;
    }

    public Akun(String id_akun, String nama_akun, String deskripsi) {
        this.id_akun = id_akun;
        this.nama_akun = nama_akun;
        this.deskripsi = deskripsi;
    }

    public String getId_akun() {
        return id_akun;
    }

    public void setId_akun(String id_akun) {
        this.id_akun = id_akun;
    }

    public String getNama_akun() {
        return nama_akun;
    }

    public void setNama_akun(String nama_akun) {
        this.nama_akun = nama_akun;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }
}
