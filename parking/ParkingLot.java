package parking;
import java.util.*;
import parking.facility.Space;
import vehicle.*;

public class ParkingLot{
    private final Space floorPlan[][];

    public ParkingLot(int floorNumber, int spaceNumber){
        if(floorNumber<1 || spaceNumber<1){
            throw new  IllegalArgumentException("Invalid floor or space number");
        }
        floorPlan = new Space[floorNumber][spaceNumber];
        for(int i=0; i<floorPlan.length; i++){
            for(int j=0; j<floorPlan[i].length; j++){
                floorPlan[i][j] = new Space(i, j);
            }
        }
    }

    public Space[][] getFloorPlan(){
        return this.floorPlan;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<floorPlan.length;i++){
            for(int j=0;j<floorPlan[0].length;j++){
                if(floorPlan[i][j].isTaken()){
                    if(floorPlan[i][j].getOccupyingCarSize() == Size.SMALL){
                        sb.append("S");
                    }else{
                        sb.append("L L");
                        j++;
                    }
                }else{
                    sb.append("X");
                }
                if(j<floorPlan[0].length-1){
                    sb.append(" ");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}