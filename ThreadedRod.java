public class ThreadedRod extends Hardware{
    private double diameter;
    private double length;
    private double threadPitch;

    public ThreadedRod(double diameter,double length,double threadPitch,final int partID, String name,int stockQuantity,double unitCost){
        super(partID, name, stockQuantity, unitCost);
        this.diameter = diameter;
        this.length = length;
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

    public void setLength(double length){
        if(length < 0 || length == 0){
            throw new IllegalArgumentException("The length can't be negative or 0.");
        }
        this.length = length;
    }    


    public double getLength(){
        return this.length;
    }

    public void setThreadPitch(double threadPitch){
        if(threadPitch < 0 || threadPitch == 0){
            throw new IllegalArgumentException("The thread pitch can't be negative or 0.");
        }
        this.threadPitch = threadPitch;
    }    

    public double getThreadPitch(){
        return this.threadPitch;
    }
}
