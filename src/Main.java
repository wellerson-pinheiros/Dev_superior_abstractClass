import entities.LegalEntity;
import entities.NaturalPerson;
import entities.Person;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main(String args[]) {

        Locale.setDefault(Locale.US);
        Scanner ler = new Scanner(System.in);
        int tax;
        System.out.print("Enter with number tax player: ");
        tax = ler.nextInt();

        List<Person> people = new ArrayList<>();
        for(int i = 1; i<=tax; i++){
            System.out.println("Tax player #" + ( i  ) + " data: ");
            System.out.print("Individual or company (i/c)? ");
            char escolha = ler.next().charAt(0);

            System.out.print("Name: ");
            ler.nextLine();
            String name = ler.nextLine();
            System.out.print("Annual income: ");
            double anualIncome = ler.nextDouble();
            if(escolha == 'i'){
                System.out.print("How many healthcare Expenses: ");
                double healthcareExpenses = ler.nextDouble();
                Person person = new NaturalPerson(healthcareExpenses, name, anualIncome);
                people.add(person);
            }
            else if ( escolha == 'c' ){
                System.out.println("Number employees");
                int numberEmployees = ler.nextInt();
                Person legalEntity = new LegalEntity(anualIncome, name,  numberEmployees);
                people.add(legalEntity);
            }
        }

        System.out.println();
        System.out.println("TAXES PAID: ");

        for(Person person : people){
            System.out.println(person);
        }
    }
}