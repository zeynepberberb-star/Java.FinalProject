public class Screwdriverbit extends Hardware {
    private double diameter;
    private String type;

    public Screwdriverbit(double diameter,String type,final int partID, String name,int stockQuantity,double unitCost){
        super(partID, name, stockQuantity, unitCost);
        this.diameter = diameter;
        this.type = type;
    }
    
    public void setDiameter(double diameter){
        if(diameter < 0 || diameter == 0){
            throw new IllegalArgumentException("The diameter can't be negative or 0.");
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
