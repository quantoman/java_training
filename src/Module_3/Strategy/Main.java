package Module_3.Strategy;

import java.util.InputMismatchException;
import java.util.Scanner;

import Module_3.Strategy.TravelStrategies.AviasalesFlightStrategy;
import Module_3.Strategy.TravelStrategies.CybertruckDriveStrategy;
import Module_3.Strategy.TravelStrategies.EagleFlightStrategy;
import Module_3.Strategy.TravelStrategies.RollerSkatingStrategy;
import Module_3.Strategy.TravelStrategies.WalkingStrategy;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите номер стратегии от 1 до 5: ");
            int choice = scanner.nextInt(); 

            RingBearer Frodo = new RingBearer("Фродо");

            System.out.println("Хоббит по имени: " + Frodo.getHobbitName() + "\n" + "Выбрана стратегия:\n" );

            if (choice == 1) {
                Frodo.setTravelStrategy(new AviasalesFlightStrategy());
            }
            else if(choice == 2) { 
                Frodo.setTravelStrategy(new CybertruckDriveStrategy()); 
            }
            else if(choice == 3) { 
                Frodo.setTravelStrategy(new EagleFlightStrategy()); 
            }
            else if(choice == 4) { 
                Frodo.setTravelStrategy(new RollerSkatingStrategy()); 
            }
            else if(choice == 5) { 
                Frodo.setTravelStrategy(new WalkingStrategy()); 
            }
            
            Frodo.goToMountDoom();
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: нужно ввести целое число!");
        }
    }
}