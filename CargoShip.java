public class CargoShip extends Ship{

    private double tonnage;

    private double maxSpeed;

    //default
    public CargoShip(){
        tonnage = 0;
        maxSpeed = 0;
    }

    public CargoShip(double tonnage, double maxSpeed){
        this.tonnage = tonnage;
        this.maxSpeed = maxSpeed;
    }

    public double getTonnage(){
        return tonnage;
    }

    public double getMaxSpeed(){
        return maxSpeed;
    }

    public void setTonnage(double tonnage){
        if(tonnage < 0){
            System.out.println("Please enter a valid input.");
            System.exit(0);
        }
        this.tonnage = tonnage;
    }

    public void setMaxSpeed(double maxSpeed){
        if(maxSpeed < 0){
            System.out.println("Please enter a valid input.");
            System.exit(0);
        }
        this.maxSpeed = maxSpeed;
    }

    public String toString(){
        return "Ship Name : " + super.getName() + "\nTonnage : " + tonnage + "\nMax Speed : " + maxSpeed;
    }
}
