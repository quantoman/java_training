package Module_3.Strategy;

public final class RingBearer {
    private final String hobbitName;
    private MountTravelStrategy travelStrategy;

    public RingBearer(String hobbitName) {
        this.hobbitName = hobbitName;
    }

    public void setTravelStrategy(MountTravelStrategy travelStrategy) {
        this.travelStrategy = travelStrategy;
    }

    public void goToMountDoom() {
        this.travelStrategy.travel();
    }

    public String getHobbitName() {
        return hobbitName;
    }
    
}