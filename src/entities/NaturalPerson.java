package entities;

public class NaturalPerson extends Person {


    private Double HealthcareExpenses;

    public NaturalPerson(Double annualIncome, String name, Double healthcareExpenses) {
        super(annualIncome, name);
        HealthcareExpenses = healthcareExpenses;
    }

    public Double getHealthcareExpenses() {
        return HealthcareExpenses;
    }

    public void setHealthcareExpenses(Double healthcareExpenses) {
        HealthcareExpenses = healthcareExpenses;
    }



    @Override
    public double calcularImposto() {
        double imposto = 0;
        double soma = getAnnualIncome() - getHealthcareExpenses();

        if(soma <= 20000.00) {
            imposto = soma * 0.15;
        }
        else {
            imposto = soma * 0.20;  // 20% para rendas acima de 20.000
        }
        return imposto;
    }

    @Override
    public String toString() {
        return  getName() + " $ " + String.format("%.2f", calcularImposto());
    }

}
