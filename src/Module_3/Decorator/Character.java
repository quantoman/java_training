package Module_3.Decorator;

public class Character implements Playable {
    @Override
    public void walk() {
        System.out.println("Медленно идет");
    }

    @Override
    public void run() {
        System.out.println("Бежит");
    }
}
