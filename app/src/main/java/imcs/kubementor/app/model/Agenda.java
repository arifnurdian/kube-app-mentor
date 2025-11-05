package imcs.kubementor.app.model;

public class Agenda {
    String id, name, description, banner, tanggal, status, penyelenggara, logo_penyelenggara, alamat, lat, lng, url;

    public Agenda() {
    }

    public Agenda(String id, String name, String description, String banner, String tanggal, String status, String penyelenggara, String logo_penyelenggara, String alamat, String lat, String lng, String url) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.banner = banner;
        this.tanggal = tanggal;
        this.status = status;
        this.penyelenggara = penyelenggara;
        this.logo_penyelenggara = logo_penyelenggara;
        this.alamat = alamat;
        this.lat = lat;
        this.lng = lng;
        this.url = url;
    }

    public Agenda(String id, String name, String description, String banner, String tanggal, String status, String penyelenggara, String logo_penyelenggara, String alamat, String lat, String lng) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.banner = banner;
        this.tanggal = tanggal;
        this.status = status;
        this.penyelenggara = penyelenggara;
        this.logo_penyelenggara = logo_penyelenggara;
        this.alamat = alamat;
        this.lat = lat;
        this.lng = lng;
    }

    public Agenda(String id, String name, String description, String banner, String tanggal, String status, String penyelenggara, String logo_penyelenggara) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.banner = banner;
        this.tanggal = tanggal;
        this.status = status;
        this.penyelenggara = penyelenggara;
        this.logo_penyelenggara = logo_penyelenggara;
    }

    public Agenda(String id, String name, String description, String banner, String tanggal, String status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.banner = banner;
        this.tanggal = tanggal;
        this.status = status;
    }

    public Agenda(String id, String banner) {
        this.id = id;
        this.banner = banner;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBanner() {
        return banner;
    }

    public void setBanner(String banner) {
        this.banner = banner;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPenyelenggara() {
        return penyelenggara;
    }

    public void setPenyelenggara(String penyelenggara) {
        this.penyelenggara = penyelenggara;
    }

    public String getLogo_penyelenggara() {
        return logo_penyelenggara;
    }

    public void setLogo_penyelenggara(String logo_penyelenggara) {
        this.logo_penyelenggara = logo_penyelenggara;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getLat() {
        return lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public String getLng() {
        return lng;
    }

    public void setLng(String lng) {
        this.lng = lng;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
