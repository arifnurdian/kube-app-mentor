package imcs.kubementor.app.model;

public class Transaksi {
    String id, jenis, nama, total, tanggal, lampiran, akun;

    public Transaksi() {
    }

    public Transaksi(String id, String jenis, String nama, String total, String tanggal, String lampiran, String akun) {
        this.id = id;
        this.jenis = jenis;
        this.nama = nama;
        this.total = total;
        this.tanggal = tanggal;
        this.lampiran = lampiran;
        this.akun = akun;
    }

    public Transaksi(String id, String jenis, String nama, String total, String tanggal, String lampiran) {
        this.id = id;
        this.jenis = jenis;
        this.nama = nama;
        this.total = total;
        this.tanggal = tanggal;
        this.lampiran = lampiran;
    }

    public Transaksi(String id, String jenis, String nama, String total, String tanggal) {
        this.id = id;
        this.jenis = jenis;
        this.nama = nama;
        this.total = total;
        this.tanggal = tanggal;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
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

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getLampiran() {
        return lampiran;
    }

    public void setLampiran(String lampiran) {
        this.lampiran = lampiran;
    }

    public String getAkun() {
        return akun;
    }

    public void setAkun(String akun) {
        this.akun = akun;
    }


}
