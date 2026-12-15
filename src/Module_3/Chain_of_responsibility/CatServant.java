package Module_3.Chain_of_responsibility;

import Module_3.Chain_of_responsibility.Duty.FeedDuty;

public class CatServant {
    FeedDuty firstStep;

    public Cat serve(Cat cat) {
        return cat;
    };
}