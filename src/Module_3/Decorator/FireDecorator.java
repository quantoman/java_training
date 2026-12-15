package Module_3.Decorator;

public class FireDecorator implements Playable{
    private final Playable playable;

    @Override
    public void walk() {
        playable.walk();
        System.out.println("Бросает огненные искры в разные стороны");
    }

    @Override
    public void run() {
        playable.run();
        System.out.println("Оставляет огненный след позади");
    }

    public FireDecorator(Playable playable) {
        this.playable = playable;
    }
}
