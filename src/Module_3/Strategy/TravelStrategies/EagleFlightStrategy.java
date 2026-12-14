package Module_3.Strategy.TravelStrategies;
import Module_3.Strategy.MountTravelStrategy;

public class EagleFlightStrategy implements MountTravelStrategy{

    @Override
    public void travel() {
        System.out.println("Летим на орлах к роковой горе");
    }
    
}
