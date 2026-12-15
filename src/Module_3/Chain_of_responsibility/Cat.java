package Module_3.Chain_of_responsibility;

public class Cat {
    private final String name;
    private boolean isHungry;
    private boolean needsAttention;
    private boolean hasDirtyLitterBox;

    public Cat(String name, boolean isHungry, boolean needsAttention, boolean hasDirtyLitterBox) {
        this.name = name;
        this.isHungry = isHungry;
        this.needsAttention = needsAttention;
        this.hasDirtyLitterBox = hasDirtyLitterBox;
    }

    public String getName() {
        return name;
    }
    public boolean isHungry() {
        return isHungry;
    }

    public boolean isNeedsAttention() {
        return needsAttention;
    }

    public boolean isHasDirtyLitterBox() {
        return hasDirtyLitterBox;
    }

    public void setHungry(boolean hungry) {
        isHungry = hungry;
    }

    public void setNeedsAttention(boolean needsAttention) {
        this.needsAttention = needsAttention;
    }

    public void setHasDirtyLitterBox(boolean hasDirtyLitterBox) {
        this.hasDirtyLitterBox = hasDirtyLitterBox;
    }
}