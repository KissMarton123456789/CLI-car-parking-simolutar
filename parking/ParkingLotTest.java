package parking;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import java.util.*;
import vehicle.*;
import parking.*;
import parking.facility.*;

public class ParkingLotTest{
    @Test
    public void testConstructorWithInvalidValues(){
        assertThrows(IllegalArgumentException.class, () -> {new ParkingLot(0, 0);});
    }

    @Test
    public void testConstructorWithMinusValue(){
        assertThrows(IllegalArgumentException.class, () -> {new ParkingLot(-5, 6);});
        assertThrows(IllegalArgumentException.class, () -> {new ParkingLot(1, -3);});
    }
    @Test
    public void testConstructorWithInvalidValuesWithMessageTest(){
        Exception illArg = assertThrows(IllegalArgumentException.class, () -> {new ParkingLot(-5, 6);});

        assertEquals("Invalid floor or space number", illArg.getMessage());
    }


    @Test
    public void testTextualRepresentation(){
        ParkingLot testPLot = new ParkingLot(2,3);
        Gate testGate = new Gate(testPLot);
        Car car1 = new Car("1", Size.SMALL, 0);
        Car car2 = new Car("2", Size.LARGE, 0);
        Car car3 = new Car("3", Size.LARGE, 1);
        Car car4 = new Car("4", Size.SMALL, 1);

        testGate.registerCars(car1, car2, car3, car4);

        assertEquals(testPLot.toString(), "S L L\nL L S\n");

    }

    @Test
    public void testTextualRepresentationWhith9Cars(){
        ParkingLot testPLot = new ParkingLot(3,5);
        Gate testGate = new Gate(testPLot);
        Car car1 = new Car("1", Size.SMALL, 0);
        Car car2 = new Car("2", Size.LARGE, 0);
        Car car3 = new Car("3", Size.LARGE, 1);
        Car car4 = new Car("4", Size.LARGE, 1);
        Car car5 = new Car("5", Size.SMALL, 1);
        Car car6 = new Car("6", Size.LARGE, 1);
        Car car7 = new Car("7", Size.SMALL, 1);
        Car car8 = new Car("8", Size.LARGE, 1);
        Car car9 = new Car("9", Size.SMALL, 1);

        testGate.registerCars(car1, car2, car3, car4, car5, car6, car7, car8, car9);
        
        assertEquals(testPLot.toString(), "S L L L L\nL L L L S\nS L L S X\n");
    }
}