package Module_3.Chain_of_responsibility;

import Module_3.Chain_of_responsibility.Duty.CleanLitterDuty;
import Module_3.Chain_of_responsibility.Duty.FeedDuty;
import Module_3.Chain_of_responsibility.Duty.PetDuty;

public class Main {
    public static void main(String[] args) {
        Cat simba = new Cat("Simba", false, true, false);

        CatServant feedDuty = new FeedDuty();
        CatServant petDuty = new PetDuty();
        CatServant cleanLitterDuty = new CleanLitterDuty();

        feedDuty.setNextStep(petDuty);
        petDuty.setNextStep(cleanLitterDuty);

        feedDuty.serve(simba);
    }
}
