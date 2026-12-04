package TravelCostCalculator;
import java.util.Scanner;

public class TravelCostCalculator {
    
    public static Scanner sc = new Scanner(System.in);

    public static void main(String args[]) {

        TravelCostCalculator t = new TravelCostCalculator();

        System.out.println("TRAVEL COST CALCULATOR ");
        System.out.println("1. Calculate fuel consumption ");
        System.out.println("2. Calculate fuel cost");
        System.out.println("3. Calculate total trip cost ");
        System.out.println("4. Calculate cost per person ");
        System.out.println("0. Quit");

        System.out.println("Choose an option: ");
        int op = sc.nextInt();

        while (op != 0) {

            if (op == 1) {
                System.out.println("Enter distance (km): ");
                double km = sc.nextDouble();
                System.out.println("Enter consumption (litres/100 km): ");
                double consumption = sc.nextDouble(); 

                System.out.printf("Fuel consumption is: %.2f litres%n", t.calculateFuel(km, consumption));

            } else if (op == 2) {
                System.out.println("Enter  litres");
                double litres = sc.nextDouble();
                System.out.println("Enter price of fuel");
                double priceFuel = sc.nextDouble();

                System.out.printf("Fuel cost is: %.2f euros%n", t.calculateFuelCost(litres, priceFuel));

            } else if (op == 3) {
                System.out.println("Enter fuel cost");
                double fuelCost = sc.nextDouble();
                System.out.println("Enter tolls");
                double tolls = sc.nextDouble();

                System.out.printf("Cost total for trip is: %.2f euros%n", t.calculateTotalCost(fuelCost, tolls));

            } else {
                System.out.println("Enter total cost");
                double totalCost = sc.nextDouble();
                System.out.println("Enter number of person");
                int person = sc.nextInt();

                double result = t.calculateCostPerPerson(totalCost, person);

                if (result == -1) {
                    System.out.println("Number of people must be greater than 0");
                } else {
                    System.out.printf("Cost per person is: %.2f euros%n", result);
                }
            }
        
            System.out.println("TRAVEL COST CALCULATOR ");
            System.out.println("1. Calculate fuel consumption ");
            System.out.println("2. Calculate fuel cost");
            System.out.println("3. Calculate total trip cost ");
            System.out.println("4. Calculate cost per person ");
            System.out.println("0. Quit");

            System.out.println("Choose an option: ");
            op = sc.nextInt();
       
        }

    }

    public double calculateFuel(double distance, double consumption) {
        return (distance * consumption) / 100 ;
    }

    public double calculateFuelCost(double litres, double pricePerLiter) {
        return litres * pricePerLiter ;
    }

    public double calculateTotalCost(double fuelCost, double tolls) {
        return fuelCost + tolls;
    }

    public double calculateCostPerPerson(double totalCost, int people) {
        if  (people > 0) {
             return totalCost / people ;
        } else {
            return -1;
        }
    }

}