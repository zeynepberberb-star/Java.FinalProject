public class Wire extends Hardware {
    private double gauge;
    private double lengthMeters;
    private String insulationColor;

    public Wire(double gauge,double lengthMeters,String insulationColor,final int partID, String name,int stockQuantity,double unitCost){
        super(partID, name, stockQuantity, unitCost);
        this.gauge = gauge;
        this.lengthMeters = lengthMeters;
        this.insulationColor = insulationColor;
    }

    public void setGauge(double gauge){
        if(gauge < 0 || gauge == 0){
            throw new IllegalArgumentException("The gauge can't be negative or 0.");
        }
        this.gauge = gauge;
    }    

    public double getGauge(){
        return this.gauge;
    }

    public void setLengthMeters(double lengthMeters){
        if(lengthMeters < 0 || lengthMeters == 0){
            throw new IllegalArgumentException("The length can't be negative or 0.");
        }
        this.lengthMeters = lengthMeters;
    }    

    public double getLengthMeters(){
        return this.lengthMeters;
    }

    public String getInsulationColor(){
        return this.insulationColor;
    }
}
