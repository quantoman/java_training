package Module_3.Chain_of_responsibility;

public abstract class CatServant {
    private CatServant nextStep;

    public void setNextStep(CatServant nextStep) {
        this.nextStep = nextStep;
    }

    public Cat serve(Cat cat) {
        if (nextStep != null) {
            return nextStep.serve(cat);
        }

        return cat;
    }
}
