public class Bearing extends Hardware implements Stackable{
    private double boreDiameter;
    private double loadRating;

    public Bearing(final int partID, String name,int stockQuantity,double unitCost,double boreDiameter, double loadRating){
        super(partID, name, stockQuantity, unitCost);
        this.boreDiameter = boreDiameter;
        this.loadRating = loadRating;
    }

    public double getBoreDiameter(){
        return this.boreDiameter;
    }

    public void setBoreDiameter(double boreDiameter) throws Exception{
        if(boreDiameter < 0 || boreDiameter == 0){
            throw new IllegalAccessException("The diameter can't be negative.");
        }
        this.boreDiameter = boreDiameter;
    }

    public double getLoadRating(){
        return this.loadRating;
    }

    public void setLoadRating(double loadRating) throws Exception{
        if(loadRating < 0 || loadRating == 0){
            throw new IllegalAccessException("The load rating can't be negative.");
        }
        this.loadRating = loadRating;
    }

    @Override
    public double getUnitCost() { return 0.05; }

    @Override
    public int maxStackHeight() { return 50; }

    @Override
    public double getFootprintArea() {
        return Math.PI * Math.pow(boreDiameter / 2, 2);
    }
}
