package Module_3.Strategy.TravelStrategies;
import Module_3.Strategy.MountTravelStrategy;

public class CybertruckDriveStrategy implements MountTravelStrategy{

    @Override
    public void travel() {
        System.out.println("Едем на кибертраке к роковой горе");
    }
    
}
