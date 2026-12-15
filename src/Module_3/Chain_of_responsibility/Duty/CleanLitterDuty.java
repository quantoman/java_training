package Module_3.Chain_of_responsibility.Duty;

import Module_3.Chain_of_responsibility.Cat;
import Module_3.Chain_of_responsibility.CatServant;

public class CleanLitterDuty extends CatServant {
    @Override
    public Cat serve(Cat cat) {
        if (cat.isHasDirtyLitterBox()) {
            System.out.println("Почистим лоток!");
            cat.setHasDirtyLitterBox(false);
        } else System.out.println("Лоток уже чист!");
        return super.serve(cat);
    }
}