package parking.facility;

import vehicle.*;
import parking.*;
import java.util.*;

public class Gate{
    private final ArrayList<Car>cars;
    private final ParkingLot parkingLot;

    public Gate(ParkingLot parkingLot){
        this.parkingLot = parkingLot;
        cars = new ArrayList<>();
    }

    private Space findTakenSpaceByCar(Car car){
        for(int i=0; i<parkingLot.getFloorPlan().length; i++){
            for(int j=0; j<parkingLot.getFloorPlan()[i].length; j++){
                if(parkingLot.getFloorPlan()[i][j].isTaken() == true && parkingLot.getFloorPlan()[i][j].getCarLicensePlate().equals(car.getLicensePlate())){
                    return parkingLot.getFloorPlan()[i][j];
                }
            }
        }
        return null;
    }

    private Space findAvailableSpaceOnFloor(int floor, Car car){
        if (car.getSpotOccupation() == Size.SMALL){
            for(int j=0; j<parkingLot.getFloorPlan()[floor].length; j++){
                if(!parkingLot.getFloorPlan()[floor][j].isTaken()){
                    return parkingLot.getFloorPlan()[floor][j];
                }
            }
        }else if(car.getSpotOccupation() == Size.LARGE){
            for(int j=0; j<parkingLot.getFloorPlan()[floor].length-1; j++){
                //System.out.println("FindAvailableSpaceOnFloor if eltt vagyok, floor érdéke: " + floor);
                if(!parkingLot.getFloorPlan()[floor][j].isTaken() &&
                   !parkingLot.getFloorPlan()[floor][j+1].isTaken()){
                    //System.out.println("A 2 isTaken értéke: " + parkingLot.getFloorPlan()[floor][j].isTaken() +" " + parkingLot.getFloorPlan()[floor][j+1].isTaken());
                    return parkingLot.getFloorPlan()[floor][j];
                }
            }
        }
        //System.err.println("Nem lehet helyet találni" + car.getSpotOccupation() + " autónak.");
        //throw new IllegalArgumentException("Nem lehet helyet találni kis autónak.");
        return null;
    }

    public Space findAnyAvailableSpaceForCar(Car car){
        for(int i=0; i<parkingLot.getFloorPlan().length; i++){
            Space findedSpace = findAvailableSpaceOnFloor(i, car);
            if(findedSpace != null){
                return findedSpace;
            }
        }
        System.err.println("Nem lehet helyet találni" + car.getSpotOccupation() + " autónak.");
        //throw new IllegalArgumentException("Nem lehet helyet találni" + car.getSpotOccupation() + " autónak.");
        return null;
    }

    public Space findPreferredAvailableSpaceForCar(Car car){
        Space findedSpace = findAvailableSpaceOnFloor(car.getPreferredFloor(), car);
        if( findedSpace != null){
            //System.out.println("65. sorban vagyok");
            return findedSpace;
        }

        for(int i=car.getPreferredFloor()-1; i>=0; i--){
            findedSpace = findAvailableSpaceOnFloor(i, car);
            if(findedSpace != null){
                //System.out.println("71. sorban vagyok, findedSpace értéke: " + findedSpace);
                return findedSpace;
            }
        }
        for(int i=car.getPreferredFloor(); i<parkingLot.getFloorPlan().length; i++){
            //System.out.println("Szia Lajos! " + i);
            findedSpace = findAvailableSpaceOnFloor(i, car);
            if(findedSpace != null){
                return findedSpace;
            }
        }
        return null;
    }

    public boolean registerCar(Car car){
        Space findedSpace = findPreferredAvailableSpaceForCar(car);
        if(findedSpace == null){
            System.err.println("Nem lehet helyet találni " + car.getSpotOccupation() + " autónak.");
            return false;
        }
        if(car.getSpotOccupation() == Size.SMALL){
            findedSpace.addOccupyingCar(car);
            this.cars.add(car);
            car.setTicketId(car.getLicensePlate() + "Registered");
            return true;
        }else{
            findedSpace.addOccupyingCar(car);
            Space nextSpace = parkingLot.getFloorPlan()[findedSpace.getFloorNumber()][findedSpace.getSpaceNumber()+1];
            nextSpace.addOccupyingCar(car);
            this.cars.add(car);
            car.setTicketId(car.getLicensePlate() + "Registered");
            return true;
        }
    
        
    }

    public void registerCars(Car... cars){
        Space findedSpace;
        for(Car car : cars){
            findedSpace = findPreferredAvailableSpaceForCar(car);
            if(findedSpace == null){
                System.err.println("Nem lehet helyet találni " + car.getSpotOccupation() + " autónak.");
                //throw new IllegalArgumentException("Nem lehet helyet találni kis autónak.");
            }else if(car.getSpotOccupation() == Size.SMALL){
                findedSpace.addOccupyingCar(car);
                this.cars.add(car);
            }else{
                findedSpace.addOccupyingCar(car);
                Space nextSpace = parkingLot.getFloorPlan()[findedSpace.getFloorNumber()][findedSpace.getSpaceNumber()+1];
                nextSpace.addOccupyingCar(car);
                this.cars.add(car);
            }
        }
    }

    public void deRegisterCar(String ticketId){
        if(ticketId == ""){
            throw new IllegalArgumentException("The car is not registered yet");
        }
        Car findedCar = null;
        for(Car car : this.cars){
            if(car.getSpotOccupation() == Size.SMALL && ticketId == car.getTicketId()){
                if(findTakenSpaceByCar(car) != null){
                    findTakenSpaceByCar(car).removeOccupyingCar();
                    findedCar = car;
                }
            }else if(car.getSpotOccupation() == Size.LARGE && ticketId == car.getTicketId()){
                if(findTakenSpaceByCar(car) != null){
                    findTakenSpaceByCar(car).removeOccupyingCar();
                    findedCar = car;
                }
                findTakenSpaceByCar(car).removeOccupyingCar();
            }
        }
        if (findedCar != null){
            this.cars.remove(findedCar);
        }
    }
}