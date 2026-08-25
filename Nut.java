import java.util.HashMap;
import java.util.Map;

public class Nut extends Hardware implements Stackable{
    private double diameter;
    private double threadPitch;

    public Nut(double diameter, double threadPitch,final int partID, String name,int stockQuantity,double unitCost){
        super(partID,name,stockQuantity,unitCost);
        this.diameter = diameter;
        this.threadPitch = threadPitch;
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

    public void setThreadPitch(double threadPitch){
        if(threadPitch < 0 || threadPitch == 0){
            throw new IllegalArgumentException("The thread pitch number can't be negative or 0.");
        }
        this.threadPitch = threadPitch;
    }
    
    public double getThreadPitch(){
        return this.threadPitch;
    }

    @Override
    public double getUnitCost(){return 0.10;}

    @Override
    public int maxStackHeight(){return 100;}

    @Override
    public double getFootprintArea(){
        return Math.PI * Math.pow(threadPitch, diameter);
    }
}
