public class Washer extends Hardware implements Stackable {
    private double outerDiameter;
    private double innerDiameter;
    private double thickness;

    public Washer(double outerDiameter,double thickness,double innerDiameter,final int partID, String name,int stockQuantity,double unitCost){
        super(partID, name, stockQuantity, unitCost);
        this.outerDiameter = outerDiameter;
        this.innerDiameter = innerDiameter;
        this.thickness = thickness;
    }

    public void outerDiameter(double outerDiameter){
        if(outerDiameter < 0 || outerDiameter == 0){
            throw new IllegalArgumentException("The outer diameter can't be negative or 0.");
        }
        this.outerDiameter = outerDiameter;
    }    

    public double getOuterDiameter(){
        return this.outerDiameter;
    }

    public void setInnerDiameter(double innerDiameter){
        if(innerDiameter < 0 || innerDiameter == 0){
            throw new IllegalArgumentException("The inner diameter can't be negative or 0.");
        }
        this.innerDiameter = innerDiameter;
    }    

    public double getInnerDiameter(){
        return this.innerDiameter;
    }

    public void setThickness(double thickness){
        if(thickness < 0 || thickness == 0){
            throw new IllegalArgumentException("The thickness can't be negative or 0.");
        }
        this.thickness = thickness;
    }    

    public double getThickness(){
        return this.thickness;
    }

    @Override
    public double getUnitCost() { return 0.05; }

    @Override
    public int maxStackHeight() { return 50; }

    @Override
    public double getFootprintArea() {
        return Math.PI * Math.pow(outerDiameter / 2, 2);
    }
}
