package imcs.kubementor.app.model;

public class Kelompok {
    String id, nama, alamat, anggota, saldo, p_saldo, kategori, foto, latitude, longitude;

    public Kelompok() {
    }

    public Kelompok(String id, String nama, String alamat, String anggota, String saldo, String p_saldo, String kategori, String foto) {
        this.id = id;
        this.nama = nama;
        this.alamat = alamat;
        this.anggota = anggota;
        this.saldo = saldo;
        this.p_saldo = p_saldo;
        this.kategori = kategori;
        this.foto = foto;
    }



    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getAnggota() {
        return anggota;
    }

    public void setAnggota(String anggota) {
        this.anggota = anggota;
    }

    public String getSaldo() {
        return saldo;
    }

    public String getP_saldo() {
        return p_saldo;
    }

    public void setP_saldo(String p_saldo) {
        this.p_saldo = p_saldo;
    }

    public void setSaldo(String saldo) {
        this.saldo = saldo;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }
}
