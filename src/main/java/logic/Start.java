package logic;

import java.util.Random;
import java.util.Scanner;

public class Start {
    public static void startProgram() {
        Scanner scanner = new Scanner(System.in);
        PlayField playField1;
        PlayField playField2;
        Player player1 = new Player("Вася");
        Player player2 = new Player("Коля");
        System.out.println("Это пробная версия морской баталии!");
        System.out.print("Вы хотите использовать своё поле? [д/н]: ");

        if(scanner.next().equals("д")){
            System.out.println("Введите размеры поля x,y");
            System.out.print("Введите x: ");
            int x = scanner.nextInt();
            System.out.print("Введите y: ");
            int y = scanner.nextInt();
            playField1 = new PlayField(x,y);
            playField2 = new PlayField(x,y);
        }
        else{
            playField1 = new PlayField(9,9);
            playField2 = new PlayField(9,9);
        }
        System.out.println("Кто ходит первым?");
        Random random = new Random();
        double a = random.nextInt(1,2);
        int turnOrder;
        if(a == 1){
            turnOrder = 1;
            System.out.println("Ходит первый игрок!");
        }
        else {
            turnOrder = 2;
            System.out.println("Ходит второй игрок!");
        }
        System.out.print("Хотите ввести тест программы? [д/н]");
        if(scanner.next().equals("н")){
            System.out.println("Сколько хотите однопалубных кораблей (не бельше 3)");
            int oneDeskShipPlayer1 = scanner.nextInt();
            int oneDeskShipPlayer2 = oneDeskShipPlayer1;

            if(turnOrder == 1){

                System.out.println("Раставляет корабли первый игрок");
                System.out.println("У тебя однопалубников:" + oneDeskShipPlayer1);
                int i = 1;
                int i1 = 1;
                while (oneDeskShipPlayer1 > 0){
                    System.out.println("Поставьте " + i + " корбль");
                    System.out.print("Введите x: ");
                    int x = scanner.nextInt();
                    System.out.print("Введите y: ");
                    int y = scanner.nextInt();
                    System.out.println("В какой ориентации хотите поставить корабль? Горизонттально или Вертикально: г/в");
                    String orientation = scanner.next();
                    OrientationShip orientationShip;
                    if(orientation.equals("г")){
                        orientationShip = OrientationShip.HORIZONTAL;
                    }
                    else orientationShip = OrientationShip.VERTICAL;

                    if(!playField1.addShip(x,y,1,orientationShip)){
                        System.out.println("Так корабль стоят не может повторите попытку");
                        continue;
                    }
                    playField1.addShip(x,y,1,orientationShip);
                    i++;
                    player1.setHp(player1.getHp()+1);

                    oneDeskShipPlayer1--;
                }
                System.out.println("Второй игрок, твоя очередь!");
                System.out.println("У тебя однопалубников " + oneDeskShipPlayer2);
                while (oneDeskShipPlayer2 > 0){
                    System.out.println("Поставьте " +i1 + "корбль");
                    System.out.print("Введите x: ");
                    int x = scanner.nextInt();
                    System.out.print("Введите y: ");
                    int y = scanner.nextInt();
                    System.out.println("В какой ориентации хотите поставить корабль? Горизонттально или Вертикально: г/в");
                    String orientation = scanner.next();
                    OrientationShip orientationShip;
                    if(orientation.equals("г")){
                        orientationShip = OrientationShip.HORIZONTAL;
                    }
                    else
                        orientationShip = OrientationShip.VERTICAL;
                    if(!playField2.addShip(x,y,1,orientationShip)){
                        System.out.println("Так корабль стоят не может повторите попытку");
                        continue;
                    }
                    playField1.addShip(x,y,1,orientationShip);
                    player2.setHp(player2.getHp()+1);
                    i1++;
                    oneDeskShipPlayer2--;
                }
            }
            else{
                int i = 0;
                int i1 = 0;
                System.out.println("Первый раставляет 2 игрок!");
                System.out.println("У тебя однопалубников " + oneDeskShipPlayer2);
                while (oneDeskShipPlayer2 > 0){
                    System.out.println("Поставьте " +i1 + "корбль");
                    System.out.print("Введите x: ");
                    int x = scanner.nextInt();
                    System.out.print("Введите y: ");
                    int y = scanner.nextInt();
                    System.out.println("В какой ориентации хотите поставить корабль? Горизонттально или Вертикально: г/в");
                    String orientation = scanner.next();
                    OrientationShip orientationShip;
                    if(orientation.equals("г")){
                        orientationShip = OrientationShip.HORIZONTAL;
                    }
                    else
                        orientationShip = OrientationShip.VERTICAL;
                    if(!playField2.addShip(x,y,1,orientationShip)){
                        System.out.println("Так корабль стоят не может повторите попытку!");
                        continue;
                    }
                    playField1.addShip(x,y,1,orientationShip);
                    player2.setHp(player2.getHp()+1);
                    i1++;
                    oneDeskShipPlayer2--;
                }
                System.out.println("Первый игрок, твоя очередб раставлять корабли!");
                System.out.println("У тебя однопалубников " + oneDeskShipPlayer1);
                while (oneDeskShipPlayer1 > 0){
                    System.out.println("Поставьте " + i + " корбль");
                    System.out.print("Введите x: ");
                    int x = scanner.nextInt();
                    System.out.print("Введите y: ");
                    int y = scanner.nextInt();
                    System.out.println("В какой ориентации хотите поставить корабль? Горизонттально или Вертикально: г/в");
                    String orientation = scanner.next();
                    OrientationShip orientationShip;
                    if(orientation.equals("г")){
                        orientationShip = OrientationShip.HORIZONTAL;
                    }
                    else orientationShip = OrientationShip.VERTICAL;

                    if(!playField1.addShip(x,y,1,orientationShip)){
                        System.out.println("Так корабль стоят не может повторите попытку");
                        continue;
                    }
                    playField1.addShip(x,y,1,orientationShip);
                    i++;
                    player1.setHp(player1.getHp()+1);

                    oneDeskShipPlayer1--;
                }
            }
        }
        else{
            playField1.addShip(0,0,1,OrientationShip.HORIZONTAL);
            player1.setHp(1);
            playField2.addShip(0,0,1, OrientationShip.HORIZONTAL);
            player2.setHp(1);
        }
        System.out.println(playField1);


        while (player1.getHp() >0 && player2.getHp() >0){
            switch (turnOrder){
                case 1:
                    System.out.println("Стреляет 1 игрок!!");
                    System.out.print("Введите x: ");
                    int x1 = scanner.nextInt();
                    System.out.print("Введите y: ");
                    int y1 = scanner.nextInt();
                    boolean fire1 = playField2.fire(x1, y1);
                    if(fire1){
                        int hp = player2.getHp();
                        player2.setHp(hp-1);
                    }
                    turnOrder = 2;
                    break;
                case 2:
                    System.out.println("Стреляет 2 игрок!!");
                    System.out.print("Введите x: ");
                    int x2 = scanner.nextInt();
                    System.out.print("Введите y: ");
                    int y2 = scanner.nextInt();
                    boolean fire2 = playField1.fire(x2, y2);
                    if(fire2){
                        int hp = player1.getHp();
                        player1.setHp(hp-1);
                    }
                    turnOrder = 1;

            }

        }
        if(player1.getHp()<=0){
            System.out.println("Игрок " +player2.getName());
        }
        if (player2.getHp()<=0){
            System.out.println("Игрок " +player1.getName());
        }

    }

}
