package Module_3.Chain_of_responsibility.Duty;

import Module_3.Chain_of_responsibility.Cat;
import Module_3.Chain_of_responsibility.CatServant;

public class PetDuty extends CatServant {
    @Override
    public Cat serve(Cat cat) {
        if (cat.isNeedsAttention()){
            System.out.println("Погладим кота!");
            cat.setNeedsAttention(false);
        } else {
            System.out.println("Погладить не получится, котан убегает!");
        }
        return super.serve(cat);
    }
}