package imcs.kubementor.app.model;

public class Notification {
    String id, tanggal, notifikasi, foto1, foto2, foto3, is_last, action;

    public Notification() {
    }

    public Notification(String id, String tanggal, String notifikasi) {
        this.id = id;
        this.tanggal = tanggal;
        this.notifikasi = notifikasi;
        this.foto1 = "";
        this.foto2 = "";
        this.foto3 = "";
        this.is_last = "";
    }

    public Notification(String id, String tanggal, String notifikasi, String foto1) {
        this.id = id;
        this.tanggal = tanggal;
        this.notifikasi = notifikasi;
        this.foto1 = foto1;
        this.foto2 = "";
        this.foto3 = "";
        this.is_last = "";
    }

    public Notification(String id, String tanggal, String notifikasi, String foto1, String foto2) {
        this.id = id;
        this.tanggal = tanggal;
        this.notifikasi = notifikasi;
        this.foto1 = foto1;
        this.foto2 = foto2;
        this.foto3 = "";
        this.is_last = "";
    }

    public Notification(String id, String tanggal, String notifikasi, String foto1, String foto2, String foto3) {
        this.id = id;
        this.tanggal = tanggal;
        this.notifikasi = notifikasi;
        this.foto1 = foto1;
        this.foto2 = foto2;
        this.foto3 = foto3;
        this.is_last = "";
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

    public String getNotifikasi() {
        return notifikasi;
    }

    public void setNotifikasi(String notifikasi) {
        this.notifikasi = notifikasi;
    }

    public String getFoto1() {
        return foto1;
    }

    public void setFoto1(String foto1) {
        this.foto1 = foto1;
    }

    public String getFoto2() {
        return foto2;
    }

    public void setFoto2(String foto2) {
        this.foto2 = foto2;
    }

    public String getFoto3() {
        return foto3;
    }

    public void setFoto3(String foto3) {
        this.foto3 = foto3;
    }

    public String getIs_last() {
        return is_last;
    }

    public void setIs_last(String is_last) {
        this.is_last = is_last;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
}
