public class Gear extends Hardware implements Stackable {
    private int teethCount;
    private String material;
    private double pitchDiameter;

    public Gear (String material,double pitchDiameter,final int partID, String name,int stockQuantity,double unitCost,int teethCount){
        super(partID, name, stockQuantity, unitCost);
        this.teethCount = teethCount;
        this.material = material;
        this.pitchDiameter = pitchDiameter;
    }

    public void setTeethCount(int teethCount){
        if(teethCount < 0 || teethCount == 0){
            throw new IllegalArgumentException("The number of teeth can't be negative or 0.");
        }
        this.teethCount = teethCount;
    }

    public int getTeethCount(){
        return this.teethCount;
    }


    public String getMaterial(){
        return this.material;
    }


   public void setPitchDiameter(double pitchDiameter){
        if(pitchDiameter < 0 || pitchDiameter == 0){
            throw new IllegalArgumentException("The pitch diameter can't be negative or 0.");
        }
        this.pitchDiameter = pitchDiameter;
    }

    
    public double getPitchDiameter(){
        return this.pitchDiameter;
    }

    @Override
    public double getUnitCost() { return 0.15; }

    @Override
    public int maxStackHeight() { return 150; }

    @Override
    public double getFootprintArea() {
        return Math.PI * Math.pow(pitchDiameter / 2, 2);

}

}
