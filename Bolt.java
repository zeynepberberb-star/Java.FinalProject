public class Bolt extends Hardware {
    private double length;
    private double diameter;
    private HeadType headType;
    
    private enum HeadType{
    HEX,SOCKET,PHILLIPS,FLAT
}
    public Bolt(double length, double diameter,final int partID, String name,int stockQuantity,double unitCost){
        super(partID, name, stockQuantity, unitCost);
        this.length = length;
        this.diameter = diameter;
    }

    public void setHeadType(HeadType headType){
        this.headType= headType;
    }

    public void setLength(double length) throws Exception{
            if(length < 0 || length == 0){
                throw new IllegalAccessException("The length can't be negative or non-existent.");
            }
            this.length = length;
        }

    public double getlength(){
        return this.length;
    }

    public void setDiameter(double diameter) throws Exception{
            if(diameter < 0 || diameter == 0){
                throw new IllegalAccessException("The diameter can't be negative.");
            }
            this.diameter = diameter;
        }

    public double getDiameter(){
        return this.diameter;
    }
}

