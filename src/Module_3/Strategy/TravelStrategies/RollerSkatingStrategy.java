package Module_3.Strategy.TravelStrategies;
import Module_3.Strategy.MountTravelStrategy;


public class RollerSkatingStrategy implements MountTravelStrategy{

    @Override
    public void travel() {
        System.out.println("Едем на роликах к роковой горе");
    }
    
}
