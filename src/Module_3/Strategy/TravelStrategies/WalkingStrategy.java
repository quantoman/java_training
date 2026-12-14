package Module_3.Strategy.TravelStrategies;
import Module_3.Strategy.MountTravelStrategy;


public class WalkingStrategy implements MountTravelStrategy{

    @Override
    public void travel() {
        System.out.println("Идем пешком к роковой горе");
    }
    
}
