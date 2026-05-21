package parking.facility;

import vehicle.Car;
import vehicle.Size;

public class Space{
    private final int floorNumber;
    private final int spaceNumber;
    private Car occupyingCar;

    public Space(int floorNumber, int spaceNumber){
        this.floorNumber = floorNumber;
        this.spaceNumber = spaceNumber;
        this.occupyingCar = null;
    }

    public int getFloorNumber(){return this.floorNumber;}
    public int getSpaceNumber(){return this.spaceNumber;}
    
    public String getCarLicensePlate (){return this.occupyingCar.getLicensePlate();}
    public Size getOccupyingCarSize (){return this.occupyingCar.getSpotOccupation();}

    public boolean isTaken(){
        if(occupyingCar == null){
            return false;
        }
        return true;
    }

    public void addOccupyingCar (Car car){
        occupyingCar = car;
    }

    public void removeOccupyingCar(){
        occupyingCar = null;
    }

}