import java.util.Scanner;

public class ShipNavigator {

    public static void main(String[] args){

        //making sure i can actually call everything i made
        Ship ship = new Ship();

        CruiseShip cruiseship = new CruiseShip();

        CargoShip cargoship = new CargoShip();

        Scanner key = new Scanner(System.in);

        System.out.println("Welcome to the ship creator.");

        boolean checker = true;

        //making it so i can initiate variables up here so i can assign them down there
        String shipType;

        String choice;

        //the main while loop which relies on boolean value "checker"
        while(checker = true){
            System.out.println("Enter the name of the ship.");

            ship.setName(key.nextLine());

            System.out.println("Enter the date of the ship.");

            ship.setDate(key.nextLine());

            System.out.println("Cruise ship or Cargo ship?");

            shipType = key.nextLine();

            if(shipType.equalsIgnoreCase("Cruise ship")){
                System.out.println("Enter passenger capacity.");

                cruiseship.setPassCap(key.nextInt());

                System.out.println("Enter crew member number.");

                cruiseship.setCrewMemNum(key.nextInt());

                System.out.println("Creating Cruise Ship..." + "\nName : " + ship.getName() + "\nDate : " + ship.getDate() + "\nPassenger Capacity : " + cruiseship.getPassCap() + "\nCrew Member Number : " + cruiseship.getCrewMemNum() );
            }
            else{
                System.out.println("Enter tonnage.");

                cargoship.setTonnage(key.nextDouble());

                System.out.println("Enter max speed.");

                cargoship.setMaxSpeed(key.nextDouble());

                System.out.println("Creating Cruise Ship..." + "\nName : " + ship.getName() + "\nDate : " + ship.getDate() + "\nTonnage : " + cargoship.getTonnage() + "\nMax Speed : " + cargoship.getMaxSpeed() );

            }

            System.out.println("Would you like to create another ship? (Yes/No)");
            key.nextLine();

            choice = key.nextLine();
            
            if(choice.equalsIgnoreCase("No")){
                System.out.println("Thank you!");
                System.exit(0);
            }

        }
    }
}
