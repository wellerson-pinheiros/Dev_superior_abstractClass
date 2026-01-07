package entities;

public class LegalEntity  extends Person {

   private Integer  numberEmployes;

    public LegalEntity(Double annualIncome, String name, Integer numberEmployes) {
        super(annualIncome, name);
        this.numberEmployes = numberEmployes;
    }

    public Integer getNumberEmployes() {
        return numberEmployes;
    }

    public void setNumberEmployes(Integer numberEmployes) {
        this.numberEmployes = numberEmployes;
    }

    @Override
    public double calcularImposto( ) {
        double imposto;

        if (getNumberEmployes() > 10  ) {
            imposto = getAnnualIncome() * 0.16;
        }
        else {
            imposto = getAnnualIncome() * 0.14;
        }
        return imposto;
    }

    @Override
    public String toString() {
        return  getName() + " $ " + String.format("%.2f", calcularImposto());
    }


}
