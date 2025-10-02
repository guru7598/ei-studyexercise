package DesignPatternDemo;

import DesignPatternDemo.Behavioral.ObserverDemo;
import DesignPatternDemo.Behavioral.StrategyDemo;
import DesignPatternDemo.Creational.FactoryDemo;
import DesignPatternDemo.Creational.SingletonDemo;
import DesignPatternDemo.Structural.AdapterDemo;
import DesignPatternDemo.Structural.DecoratorDemo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Design Patterns Demo ===");
            System.out.println("1. Observer Pattern (Behavioral)");
            System.out.println("2. Strategy Pattern (Behavioral)");
            System.out.println("3. Singleton Pattern (Creational)");
            System.out.println("4. Factory Pattern (Creational)");
            System.out.println("5. Adapter Pattern (Structural)");
            System.out.println("6. Decorator Pattern (Structural)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    ObserverDemo.main(null);
                    break;
                case 2:
                    StrategyDemo.main(null);
                    break;
                case 3:
                    SingletonDemo.main(null);
                    break;
                case 4:
                    FactoryDemo.main(null);
                    break;
                case 5:
                    AdapterDemo.main(null);
                    break;
                case 6:
                    DecoratorDemo.main(null);
                    break;
                case 0:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
