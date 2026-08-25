import java.util.HashMap;
import java.util.Map;

public abstract class Hardware {
    private final int partID;
    private String name;
    private int stockQuantity;
    private double unitCost;

    public Hardware(final int partID, String name,int stockQuantity,double unitCost){
        this.partID = partID;
        this.name = name;
        this.stockQuantity = stockQuantity;
        this.unitCost = unitCost;
    }

    public void setpartID(int partID){
        if(partID < 0){
            throw new IllegalArgumentException("The part ID can't be negative.");
        }
    }    

    public int getpartID(){
        return partID;
    }

    public void setStockQuantity(int stockQuantity){
        if(stockQuantity < 0 ){
            throw new IllegalArgumentException("The stock quantity can't be negative.");
        }
        this.stockQuantity = stockQuantity;
    }  
    
    public int getStockQuantity(){
        return this.stockQuantity;
    }

    public void setUnitCost(double unitCost){
        if(unitCost < 0 || unitCost == 0){
            throw new IllegalArgumentException("The unit cost can't be negative or 0.");
        }
        this.unitCost = unitCost;
    } 

    public double getUnitCost(){
        return this.unitCost;
    }

    public String getName(){
        return this.name;
    }

    public abstract String getCategoryDetails();

    @Override
    public String toString(){
        return "Hardware: " + "partID" + partID + "\n" + "Name: " + name + "\n";
    }

    @Override
    public boolean equals(Object object) {
        if(this == object) return true;
        if(!(object instanceof Hardware))return false;
        Hardware other = (Hardware) object;
        return this.partID == other.partID;    
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(partID);
    }

}


