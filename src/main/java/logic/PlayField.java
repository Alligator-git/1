package logic;

import java.util.ArrayList;


public class PlayField {
    private final int width;
    private final int height;
    ArrayList<ArrayList<Ship>> field = new ArrayList<>();

    public PlayField(int wight, int height) {
        this.width = wight;
        this.height = height;
        for (int i = 0; i < height; i++) {
            ArrayList<Ship> row = new ArrayList<>();
            for (int j = 0; j < width; j++) {
                row.add(null);
            }
            field.add(row);
        }
    }



    public boolean fire(int x, int y) {

       if(field.get(x).get(y) == null){
           System.out.println("Мимо!!");
           return false;
       }
       field.get(x).get(y).setDestroy(true);
        System.out.println("Попадание");
       return true;
    }

    public boolean addShip(int x, int y, int numberOfDecks, OrientationShip isHorizontal) {

        if (isHorizontal == OrientationShip.HORIZONTAL && (x + numberOfDecks > width)) return false;
        if (!(isHorizontal == OrientationShip.VERTICAL) && (y + numberOfDecks > height)) return false;

        int startX = x - 1;
        int startY = y - 1;
        int endX;
        if (isHorizontal.equals(OrientationShip.HORIZONTAL)) {
            endX = numberOfDecks;
        } else endX = x + 1;

        int endY;
        if (isHorizontal.equals(OrientationShip.VERTICAL)) {
            endY = y + numberOfDecks;
        } else endY = y + 1;

        for (int i = startY; i <= endY; i++) {
            for (int j = startX; j <= endX; j++) {
                if (thereIsAShip(j, i)) {
                    return false;
                }
            }
        }
        Ship newShip = new Ship(numberOfDecks);
        for (int i = 0; i < numberOfDecks; i++) {
            if (isHorizontal.equals(OrientationShip.HORIZONTAL)) {
                field.get(y).set(x + i, newShip);
            } else {
                field.get(y + i).set(x, newShip);
            }


        }
        return true;
    }
    private boolean thereIsAShip(int x, int y) {

        if (x < 0 || x >= width || y < 0 || y >= height) {
            return false;
        }
        return field.get(y).get(x) != null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i != width; i++){
            for (int z = 0; z != height; z++){
                stringBuilder.append(field.get(i).get(z));
            }
            stringBuilder.append("\n");
        }

        return stringBuilder.toString();
    }
}