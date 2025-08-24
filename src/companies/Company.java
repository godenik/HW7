package companies;
import companies.deals.Deal;
import companies.taxes.TaxSystem;

public class Company {
    private String title;
    private int debit;
    private int credit;
    private TaxSystem taxSystem;

    public Company(String title, TaxSystem taxSystem) {
        this.title = title;
        this.taxSystem = taxSystem;
    }

    public void shiftMoney(int amount) {
        if (amount > 0) {
            debit += amount;
        } else {
            credit -= amount;
        }
    }

    public void setTaxSystem(TaxSystem taxSystem) {
        this.taxSystem = taxSystem;
    }
    public void payTaxes() {
        int tax = taxSystem.calcTaxFor(debit, credit);
        System.out.printf("Компания %s уплатила налог в размере: %d руб.\n", title, tax);
        debit = 0;
        credit = 0;
    }
    public int applyDeals(Deal[] deals) {
        for (Deal deal : deals) {
            shiftMoney(+deal.getDebitChange());
            shiftMoney(-deal.getCreditChange());
        }
        int balance = debit - credit;
        payTaxes();
        return balance;
    }
}
