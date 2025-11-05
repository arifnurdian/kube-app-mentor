package imcs.kubementor.app.model;

import java.util.ArrayList;

public class Laporan {
    String id, tanggal, judul, status, isi, kelompok;
    ArrayList<String> lampiran;

    public Laporan() {
    }


    public Laporan(String id, String tanggal, String judul, String status, String isi, ArrayList<String> lampiran) {
        this.id = id;
        this.tanggal = tanggal;
        this.judul = judul;
        this.status = status;
        this.isi = isi;
        this.lampiran = lampiran;
    }

    public String getKelompok() {
        return kelompok;
    }

    public void setKelompok(String kelompok) {
        this.kelompok = kelompok;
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

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getIsi() {
        return isi;
    }

    public void setIsi(String isi) {
        this.isi = isi;
    }

    public ArrayList<String> getLampiran() {
        return lampiran;
    }

    public void setLampiran(ArrayList<String> lampiran) {
        this.lampiran = lampiran;
    }
}
