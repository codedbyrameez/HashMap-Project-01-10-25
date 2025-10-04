import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)  throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        HashMap<String, String> CapitalCities = new HashMap<>();
        CapitalCities.put("Sindh", "(Karachi)");
        CapitalCities.put("India", "(Delhi)");
        CapitalCities.put("Bangladesh", "(Dhaka)");
        CapitalCities.put("SriLanka", "(Colombo)");
        CapitalCities.put("Usa", "(Washington DC)");
        CapitalCities.put("England", "(London)");
        CapitalCities.put("Pakistan", "(Islamabad)");
        CapitalCities.put("China", "(Beijing)");
        CapitalCities.put("Japan", "(Tokyo)");
        CapitalCities.put("France", "(Paris)");
        CapitalCities.put("Germany", "(Berlin)");
        CapitalCities.put("Canada", "(Ottawa)");
        CapitalCities.put("Australia", "(Canberra)");
        CapitalCities.put("Russia", "(Moscow)");
        CapitalCities.put("Italy", "(Rome)");
        CapitalCities.put("Spain", "(Madrid)");
        CapitalCities.put("Brazil", "(Brasilia)");
        CapitalCities.put("South Africa", "(Pretoria)");
        CapitalCities.put("Nepal", "(Kathmandu)");
        CapitalCities.put("Turkey", "(Ankara)");
        CapitalCities.put("Netherlands", "(Amsterdam)");

        int choice;
        System.out.println("1-Countries");
        System.out.println("2-Specific Country");
        System.out.println("3-Size");
        System.out.print("Enter your choice: ");
        choice = scanner.nextInt();
        scanner.nextLine();
        if(choice==1){
            for(String i : CapitalCities.keySet()){
                System.out.println("Country: " + i + " \nCapital: " + CapitalCities.get(i));
                Thread.sleep(1000);
            }
        }else if(choice==2){
            System.out.print("Enter country name to know its capital: ");
            String country = scanner.nextLine();
            if (CapitalCities.containsKey(country)) {
                System.out.println("Capital of " + country + " is " + CapitalCities.get(country));
            } else {
                System.out.println("Sorry! Country not found in the list.");
            }
        }else if(choice==3){
            System.out.println("Number of available countries: " + CapitalCities.size());
        }
        scanner.close();
    }
}