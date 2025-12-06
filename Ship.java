public class Ship {

    private String shipName;

    private String date;

    //default
    public Ship(){
        shipName = "";
        date = "";
    }

    public Ship(String shipName, String date){
        this.shipName = shipName;
        this.date = date;
    }

    public String getName(){
        return shipName;
    }

    public String getDate(){
        return date;
    }

    public void setName(String shipName){
        this.shipName = shipName;
    }

    public void setDate(String date){
        this.date = date;
    }

    public String toString(){
        return "Ship name : " + shipName + "\nDate : " + date;
    }

}
