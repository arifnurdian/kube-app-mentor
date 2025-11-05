package imcs.kubementor.app.model;

public class Bantuan {
    String id, tanggal, nama, total;

    public Bantuan() {
    }

    public Bantuan(String id, String tanggal, String nama, String total) {
        this.id = id;
        this.tanggal = tanggal;
        this.nama = nama;
        this.total = total;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }
}
