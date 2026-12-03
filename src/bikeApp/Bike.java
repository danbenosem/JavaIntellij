package bikeApp;

public class Bike {

    private int speed;
    private int gear;
    private int incline;
    private boolean turnedOn;

    public Bike() {
        speed = 0;
        gear = 1;
        incline = 0;
        turnedOn = false;
    }

    public void turnOn() {
        turnedOn = true;
    }

    public void turnOff() {
        turnedOn = false;
        speed = 0;
    }

    public void setGear(int gear) {
        if (gear < 1 || gear > 4) {
            throw new IllegalArgumentException("Gear must be between 1 and 4");
        }

        this.gear = gear;
    }

    public void setIncline(int incline) {
        if (incline < 0) {
            throw new IllegalArgumentException("Incline cannot be negative");
        }

        this.incline = incline;
    }

    public void accelerate() {
        if (turnedOn) {
            speed = speed + gear - incline;
            if (speed < 0) {
                speed = 0;
            }
        }
    }

    public void decelerate() {
        if (turnedOn) {
            speed = speed - gear;
            if (speed < 0) {
                speed = 0;
            }
        }
    }

    public int getSpeed() {
        return speed;
    }

    public int getGear() {
        return gear;
    }

    public int getIncline() {
        return incline;
    }

    public boolean isTurnedOn() {
        return turnedOn;
    }
}
