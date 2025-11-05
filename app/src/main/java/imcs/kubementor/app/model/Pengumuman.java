package imcs.kubementor.app.model;

public class Pengumuman {
    String id, tanggal, pengumuman;

    public Pengumuman() {
    }

    public Pengumuman(String id, String tanggal, String pengumuman) {
        this.id = id;
        this.tanggal = tanggal;
        this.pengumuman = pengumuman;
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

    public String getPengumuman() {
        return pengumuman;
    }

    public void setPengumuman(String pengumuman) {
        this.pengumuman = pengumuman;
    }
}
