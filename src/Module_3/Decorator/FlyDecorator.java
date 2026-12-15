package Module_3.Decorator;

public class FlyDecorator implements Playable{
    private final Playable playable;

    @Override
    public void walk() {
        playable.walk();
        System.out.println("Затем улетает");
    }

    @Override
    public void run() {
        playable.run();
        System.out.println("Разогнавшись сильно, взлетает");
    }

    public FlyDecorator(Playable playable) {
        this.playable = playable;
    }
}
