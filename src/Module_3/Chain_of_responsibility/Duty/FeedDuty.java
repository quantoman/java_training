package Module_3.Chain_of_responsibility.Duty;

import Module_3.Chain_of_responsibility.Cat;
import Module_3.Chain_of_responsibility.CatServant;

public class FeedDuty extends CatServant {
    @Override
    public Cat serve(Cat cat) {
        if (cat.isHungry()) {
            System.out.println("Покормим кота!");
            cat.setHungry(false);
        } else System.out.println("Котан не голоден!");

        return super.serve(cat);
    }
}
