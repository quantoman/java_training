package Module_3.Strategy.TravelStrategies;
import Module_3.Strategy.MountTravelStrategy;


public class AviasalesFlightStrategy implements MountTravelStrategy {
    @Override
    public void travel() {
        System.out.println("Летим на Авиасейлс к роковой горе");
    }
}
