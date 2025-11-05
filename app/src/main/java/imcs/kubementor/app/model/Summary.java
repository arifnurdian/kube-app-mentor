package imcs.kubementor.app.model;

public class Summary {
    String type,label, amount;

    public Summary() {
    }

    public Summary(String type, String label, String amount) {
        this.type = type;
        this.label = label;
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }
}
