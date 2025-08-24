package companies.deals;

public class Deal {
    private String comment;
    private int debitChange;
    private int creditChange;


    public Deal(String comment, int debitChange, int creditChange) {
        this.debitChange = debitChange;
        this.creditChange = creditChange;
        this.comment = comment;
    }

    public int getDebitChange() {
        return debitChange;
    }

    public int getCreditChange() {
        return creditChange;
    }
}
