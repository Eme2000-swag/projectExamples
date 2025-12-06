public class CruiseShip extends Ship{

    private int passCap;

    private int crewMemNum;

    //default
    public CruiseShip(){
        passCap = 0;
        crewMemNum = 0;
    }

    public CruiseShip(int passCap,int crewMemNum){
        this.passCap = passCap;
        this.crewMemNum = crewMemNum;
    }

    public int getPassCap(){
        return this.passCap;
    }

    public int getCrewMemNum(){
        return this.crewMemNum;
    }

    public void setPassCap(int passCap){
        if(passCap < 0){
            System.out.println("Please enter a valid input.");
            System.exit(0);
        }
        this.passCap = passCap;
    }

    public void setCrewMemNum(int crewMemNum){
        if(crewMemNum < 0){
            System.out.println("Please enter a valid input.");
            System.exit(0);
        }
        this.crewMemNum = crewMemNum;
    }

    public String toString(){
        return "Ship name : " + super.getName() + "\nPassenger Capacity : " + passCap + "\nCrew Member Amount : " + crewMemNum;
    }
}
