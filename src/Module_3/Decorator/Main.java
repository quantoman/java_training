package Module_3.Decorator;

public class Main {
    public static void main(String[] args) {
        Playable character = new Character();
        character.walk();
        character.run();

        System.out.println("\n");

        character = new FireDecorator(character);
        character.walk();
        character.run();

        System.out.println("\n");

        character = new FlyDecorator(character);
        character.walk();
        character.run();
    }
}
