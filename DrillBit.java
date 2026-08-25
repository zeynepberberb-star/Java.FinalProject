public class DrillBit extends Hardware {
    private double diameter;
    private String type;

    public DrillBit(double diameter,String type,final int partID, String name,int stockQuantity,double unitCost){
        super(partID, name, stockQuantity, unitCost);
        this.diameter = diameter;
        this.type = type;
    }

    public void setDiameter(double diameter) throws Exception{
        if(diameter < 0 || diameter == 0){
            throw new IllegalAccessException("The diameter can't be negative or non-existent.");
        }
        this.diameter = diameter;
    }

    public double getDiameter(){
        return this.diameter;
    }

    
    public String getType(){
        return this.type;
    }
}
