package PresentationLayer;
import java.util.Scanner;
import BusinessLayer.*;
import BusinessLayer.Opponent;

import java.util.ArrayList;
import java.util.Random;

public class TBGame {
    static ArrayList<Opponent> opponentList;
    //queue
    int numberOfHumans;


    public class Menu{}

    public static ArrayList<Opponent> getOpponentList() {
        return opponentList;
    }

    public TBGame() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("number of humans");
        numberOfHumans= scanner.nextInt();

    }

    public ArrayList<Human> createHumans(){
        ArrayList<Human> humanArrayList = new ArrayList<>();
        int randomType;
        String charName;
        for(int i = 0; i<numberOfHumans;i++){
            Random random = new Random();
            randomType = random.nextInt(1,5);
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter name for your character "+ (i+1)+ " " );
            charName=scanner.nextLine();
            switch(randomType){
                case 0:
                    Hunter hunter = new Hunter();
                    hunter.setName(charName);
                    humanArrayList.add(hunter);
                    System.out.println("hunter created");
                    break;
                case 1:
                    Knight knight = new Knight();
                    knight.setName(charName);
                    humanArrayList.add(knight);
                    System.out.println("knight created");
                    break;
                case 2:
                    Squire squire = new Squire();
                    squire.setName(charName);
                    humanArrayList.add(squire);
                    System.out.println("squire created");
                    break;
                case 3:
                    Villager villager = new Villager();
                    villager.setName(charName);
                    humanArrayList.add(villager);
                    System.out.println("villager created");
                    break;
                default:
                    //exception için kullanılır




            }

        }
        return humanArrayList;
    }



    public ArrayList<Opponent> createOpponents(){
        ArrayList<Opponent> opponentList = new ArrayList<>();
        Random random = new Random();
        int numberOfOpponents = random.nextInt(1,5); //1 to 4

        for(int i = 0; i<numberOfOpponents;i++){
            int typeOfOpponent = random.nextInt(4);
            switch(typeOfOpponent){
                case 0:
                    Goblin goblin = new Goblin();
                    goblin.setId(i);
                    opponentList.add(goblin);
                    break;
                case 1:
                    Slime slime = new Slime();
                    slime.setId(i);
                    opponentList.add(slime);
                    break;
                case 2:
                    Orc orc = new Orc();
                    orc.setId(i);
                    opponentList.add(orc);
                    break;
                case 3:
                    Wolf wolf = new Wolf();
                    wolf.setId(i);
                    opponentList.add(wolf);
                    break;
            }
        }
        return opponentList;
    }
}