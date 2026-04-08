package myProjects;

import java.util.Scanner;
import java.util.ArrayList;

public class Metals_App {
	
	// Structure to hold the metal data
	static class Metal {
        String name;
        double density, meltF, boilF, hardness;

        Metal(String n, double d, double mF, double bF, double h) {
            this.name = n;
            this.density = d;
            this.meltF = mF;
            this.boilF = bF;
            this.hardness = h;
        }
    }

	// Main line
	public static void main(String[] args) {
		Scanner userinput = new Scanner(System.in);
		ArrayList<Metal> inventory = new ArrayList<>();

        while (true) {
            System.out.println("\nEnter metal details (or type 'exit' to see full table and quit):");
            System.out.print("Name: ");
            String name = userinput.next();
            if (name.equalsIgnoreCase("exit")) break;

            // Data collection section
            double density = getValidDouble(userinput, "Density (g/cm^3): ");
            double meltC = getValidDouble(userinput, "Melting Point (°C): ");
            double boilC = getValidDouble(userinput, "Boiling Point (°C): ");
            double hardness = getValidDouble(userinput, "Hardness (0-10): ");

            // Convert and store
            inventory.add(new Metal(
                    name, 
                    density, 
                    celsiusToFahrenheit(meltC), 
                    celsiusToFahrenheit(boilC), 
                    hardness
            		));
        }
        
        displayTable(inventory);
        userinput.close();
    }
	
	// Checks to see if entered value is a a double, if not it asks again
	public static double getValidDouble(Scanner sc, String prompt) {
		System.out.print(prompt);
		while (!sc.hasNextDouble()) {
			System.out.println("Error: Please enter a valid number.");
			System.out.print(prompt);
			sc.next();
		}
		return sc.nextDouble();
	}

    // Convert to Fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // displayTable goes through the list and prints it in a formatted UI
    public static void displayTable(ArrayList<Metal> metals) {
    	System.out.println("\n--- ULTIMATE COMPUTER: METAL DATA ---");
        System.out.printf("%-12s | %-8s | %-10s | %-10s | %-8s%n", 
                          "Metal", "Density", "Melt (F)", "Boil (F)", "Hardness");
        System.out.println("------------------------------------------------------------------");
        
        for (Metal m : metals) {
        	System.out.printf("%-12s | %-8.2f | %-10.1f | %-10.1f | %-8.1f%n", 
                    m.name, m.density, m.meltF, m.boilF, m.hardness);
        }
    }
}
