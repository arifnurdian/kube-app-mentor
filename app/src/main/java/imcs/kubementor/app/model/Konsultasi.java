package imcs.kubementor.app.model;

public class Konsultasi {
    String id, foto, nama, tanggal, penerima;
    int unread;

    public Konsultasi() {
    }

    public Konsultasi(String id, String foto, String nama, String tanggal, String penerima, int unread) {
        this.id = id;
        this.foto = foto;
        this.nama = nama;
        this.tanggal = tanggal;
        this.penerima = penerima;
        this.unread = unread;
    }

    public Konsultasi(String id, String foto, String nama, String tanggal, int unread) {
        this.id = id;
        this.foto = foto;
        this.nama = nama;
        this.tanggal = tanggal;
        this.unread = unread;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public int getUnread() {
        return unread;
    }

    public void setUnread(int unread) {
        this.unread = unread;
    }

    public String getPenerima() {
        return penerima;
    }

    public void setPenerima(String penerima) {
        this.penerima = penerima;
    }
}
