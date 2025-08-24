package companies;

import companies.deals.Deal;
import companies.deals.Expenditure;
import companies.deals.Sale;
import companies.taxes.TaxSystem15;
import companies.taxes.TaxSystem6;

class Main {
    public static void main(String[] args) {

        Company company = new Company("Все Хорошо", new TaxSystem6());
//        company.shiftMoney(1000);
//        company.shiftMoney(1200);
//        company.shiftMoney(3000);
//        company.shiftMoney(-1000);
//        company.payTaxes();
//
//        company.setTaxSystem(new TaxSystem15());
//        company.shiftMoney(1000);
//        company.shiftMoney(1200);
//        company.shiftMoney(3000);
//        company.shiftMoney(-1000);
//        company.payTaxes();

        company.applyDeals(new Deal[]{
                new Sale("Фундук", 2000),
                new Sale("Груши", 500),
                new Expenditure("Фундук", 700),
                new Expenditure("Груши", 100),
        });

        company.setTaxSystem(new TaxSystem15());
        company.applyDeals(new Deal[] {
                new Sale("Фундук", 2000),
                new Sale("Груши", 500),
                new Expenditure("Фундук", 700),
             new Expenditure("Груши", 100),
        });
    }


}