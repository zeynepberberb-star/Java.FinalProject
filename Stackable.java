public interface Stackable {
    int maxStackHeight();
    double getFootprintArea();

    default boolean canStackWith(int currentCount){
        return currentCount < maxStackHeight();
    }
    double getUnitCost();

}
