package imcs.kubementor.app.model;

public class BantuanDetail {
    String id, jenis, satuan, volume, harga, subtotal;

    public BantuanDetail() {
    }

    public BantuanDetail(String id, String jenis, String satuan, String volume, String harga, String subtotal) {
        this.id = id;
        this.jenis = jenis;
        this.satuan = satuan;
        this.volume = volume;
        this.harga = harga;
        this.subtotal = subtotal;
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

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    public String getVolume() {
        return volume;
    }

    public void setVolume(String volume) {
        this.volume = volume;
    }

    public String getHarga() {
        return harga;
    }

    public void setHarga(String harga) {
        this.harga = harga;
    }

    public String getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(String subtotal) {
        this.subtotal = subtotal;
    }
}
