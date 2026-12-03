package bikeApp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BikeTest {

    @Test
    public void testBikeCanBeTurnedOn() {
        Bike bike = new Bike();

        bike.turnOn();

        assertTrue(bike.isTurnedOn());
    }

    @Test
    public void testBikeCanBeTurnedOff() {
        Bike bike = new Bike();
        bike.turnOn();
        bike.accelerate();

        bike.turnOff();

        assertFalse(bike.isTurnedOn());
        assertEquals(0, bike.getSpeed());
    }

    @Test
    public void testBikeCanAccelerateInGearOne() {
        Bike bike = new Bike();
        bike.turnOn();
        bike.setGear(1);

        bike.accelerate();

        assertEquals(1, bike.getSpeed());
    }

    @Test
    public void testBikeCanAccelerateInGearTwo() {
        Bike bike = new Bike();
        bike.turnOn();
        bike.setGear(2);

        bike.accelerate();

        assertEquals(2, bike.getSpeed());
    }

    @Test
    public void testBikeCanDecelerateInGearOne() {
        Bike bike = new Bike();
        bike.turnOn();
        bike.setGear(1);
        bike.accelerate();
        bike.accelerate();

        bike.decelerate();

        assertEquals(1, bike.getSpeed());
    }

    @Test
    public void testInclineSlowsAcceleration() {
        Bike bike = new Bike();
        bike.turnOn();
        bike.setGear(2);
        bike.setIncline(1);

        bike.accelerate();

        assertEquals(1, bike.getSpeed());
    }

    @Test
    public void testBikeDoesNotAccelerateWhenTurnedOff() {
        Bike bike = new Bike();

        bike.accelerate();

        assertEquals(0, bike.getSpeed());
    }
}
