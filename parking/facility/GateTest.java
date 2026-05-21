package parking.facility;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import java.util.*;
import vehicle.*;
import parking.*;
import parking.facility.*;

public class GateTest{

    ParkingLot test1By2PLot = new ParkingLot(1,2);
    Gate test1By2Gate = new Gate(test1By2PLot);

    Car small1 = new Car("1", Size.SMALL, 0);
    Car large1 = new Car("2", Size.LARGE, 0);
    Car large2 = new Car("3", Size.LARGE, 1);
    Car small2 = new Car("4", Size.SMALL, 1);


    @Test
    public void testFindAnyAvailableSpaceForCar(){
        ParkingLot test1By1PLot = new ParkingLot(1,1);
        Gate test1By1Gate = new Gate(test1By1PLot);

        assertEquals(null, test1By1Gate.findAnyAvailableSpaceForCar(large1));
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', textBlock = """
        1 | SMALL | 0
        2 | LARGE | 0
    """)
    public void testFindPreferredAvailableSpaceForCar(String plate, Size size, int preferredFloor){
        Car testCar = new Car(plate, size, preferredFloor);
        assertEquals(false, test1By2Gate.findPreferredAvailableSpaceForCar(testCar)
                                .isTaken());
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', textBlock = """
        1 | LARGE | 0
        2 | SMALL | 0
    """)
    public void testRegisterCar(String plate, Size size, int preferredFloor){
        Car testCar = new Car(plate, size, preferredFloor);

        assertEquals(true, test1By2Gate.registerCar(testCar));
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', textBlock = """
        1 | LARGE | 0
        2 | SMALL | 0
    """)
    public void testDeRegisterCar(String palte, Size size, int preferredFloor){
        Car testCar = new Car(palte, size, preferredFloor);

        Space testSpace = test1By2Gate.findPreferredAvailableSpaceForCar(testCar);
        test1By2Gate.registerCar(testCar);
        assertEquals(true, testSpace.isTaken());
        test1By2Gate.deRegisterCar(testCar.getTicketId());
        
        assertEquals(false, testSpace.isTaken());

    }
}