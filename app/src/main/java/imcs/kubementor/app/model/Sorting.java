package imcs.kubementor.app.model;

public class Sorting {
    String sort, description;

    public Sorting(String sort, String description) {
        this.sort = sort;
        this.description = description;
    }

    public String getSort() {
        return sort;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
