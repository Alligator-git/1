package logic;

public class Ship {
    private final int numberOfDecks;
    OrientationShip orientationShip;
    public Ship(int numberOfDecks) {
        this.numberOfDecks = numberOfDecks;
    }
    boolean destroy = false;

    public void setOrientationShip(OrientationShip orientationShip) {
        this.orientationShip = orientationShip;
    }

    public int getNumberOfDecks() {
        return numberOfDecks;
    }

    public boolean isDestroy() {
        return destroy;
    }

    public void setDestroy(boolean destroy) {
        this.destroy = destroy;
    }


}
