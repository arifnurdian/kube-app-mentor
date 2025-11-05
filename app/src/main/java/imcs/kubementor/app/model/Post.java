package imcs.kubementor.app.model;

public class Post {
    String id, title, post_date, content, icon_url, author, picture, url, category, file_picture, post_status;

    public Post() {
    }

    public Post(String id, String title, String post_date, String content, String icon_url, String author, String picture, String url, String category, String file_picture, String post_status) {
        this.id = id;
        this.title = title;
        this.post_date = post_date;
        this.content = content;
        this.icon_url = icon_url;
        this.author = author;
        this.picture = picture;
        this.url = url;
        this.category = category;
        this.file_picture = file_picture;
        this.post_status = post_status;
    }

    public Post(String id, String title, String post_date, String content, String icon_url, String author, String picture, String url) {
        this.id = id;
        this.title = title;
        this.post_date = post_date;
        this.content = content;
        this.icon_url = icon_url;
        this.author = author;
        this.picture = picture;
        this.url = url;
    }

    public Post(String id, String title, String post_date, String content, String icon_url, String author, String picture) {
        this.id = id;
        this.title = title;
        this.post_date = post_date;
        this.content = content;
        this.icon_url = icon_url;
        this.author = author;
        this.picture = picture;
    }



    public Post(String id, String title, String post_date, String content, String icon_url) {
        this.id = id;
        this.title = title;
        this.post_date = post_date;
        this.content = content;
        this.icon_url = icon_url;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPost_date() {
        return post_date;
    }

    public void setPost_date(String post_date) {
        this.post_date = post_date;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getIcon_url() {
        return icon_url;
    }

    public void setIcon_url(String icon_url) {
        this.icon_url = icon_url;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getFile_picture() {
        return file_picture;
    }

    public void setFile_picture(String file_picture) {
        this.file_picture = file_picture;
    }

    public String getPost_status() {
        return post_status;
    }

    public void setPost_status(String post_status) {
        this.post_status = post_status;
    }
}
