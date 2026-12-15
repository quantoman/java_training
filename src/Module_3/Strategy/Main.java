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

            RingBearer frodo = new RingBearer("Фродо");

            System.out.println("Хоббит по имени: " + frodo.getHobbitName() + "\n" + "Выбрана стратегия:\n" );

            if (choice < 1 || choice > 5) {
                throw  new InputMismatchException();
            }

            switch (choice) {
                case 1: frodo.setTravelStrategy(new AviasalesFlightStrategy());
                    break;
                case 2: frodo.setTravelStrategy(new CybertruckDriveStrategy());
                    break;
                case 3: frodo.setTravelStrategy(new EagleFlightStrategy());
                    break;
                case 4: frodo.setTravelStrategy(new WalkingStrategy());
                    break;
                case 5: frodo.setTravelStrategy(new RollerSkatingStrategy());
                    break;
            }
            
            frodo.goToMountDoom();
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: введите число от 1 до 5!");
        }
    }
}