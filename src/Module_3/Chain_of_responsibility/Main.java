package Module_3.Chain_of_responsibility;

public class Main {
    public static void main(String[] args) {
        Cat simba = new Cat("Simba", true, true, false);

        CatServant aslan = new CatServant();
        aslan.serve(simba);
    }
}