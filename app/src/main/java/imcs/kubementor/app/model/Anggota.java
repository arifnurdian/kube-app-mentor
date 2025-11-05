package imcs.kubementor.app.model;

public class Anggota {
    String id, id_kelompok, nama, nik, foto, jabatan;

    public Anggota() {
    }

    public Anggota(String nama, String nik, String foto, String jabatan) {
        this.nama = nama;
        this.nik = nik;
        this.foto = foto;
        this.jabatan = jabatan;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId_kelompok() {
        return id_kelompok;
    }

    public void setId_kelompok(String id_kelompok) {
        this.id_kelompok = id_kelompok;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNik() {
        return nik;
    }

    public void setNik(String nik) {
        this.nik = nik;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }
}
