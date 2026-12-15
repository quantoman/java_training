package Module_3.Chain_of_responsibility.Duty;

import Module_3.Chain_of_responsibility.Cat;
import Module_3.Chain_of_responsibility.CatServant;

public class CleanLitterDuty extends CatServant {
    @Override
    public Cat serve(Cat cat) {
        return super.serve(cat);
    }
}