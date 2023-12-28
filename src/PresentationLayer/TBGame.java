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

    public static ArrayList<Opponent> getOpponentList() {
        return opponentList;
    }

    public TBGame() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("number of humans");
        numberOfHumans= scanner.nextInt();

    }


    //private olacak
    public class Menu{
    }


    //private olacak
    public class Initializer{
        public ArrayList<Opponent> createOpponents(){
            ArrayList<Opponent> opponentList = new ArrayList<>();
            Random random = new Random();
            int numberOfOpponents = random.nextInt(1,5); //1 to 4

            for(int i = 0; i<numberOfOpponents;i++){
                int typeOfOpponent = random.nextInt(4);
                switch(typeOfOpponent){
                    case 0:
                        Goblin goblin = new Goblin();
                        goblin.setOpponentId(i+1);
                        opponentList.add(goblin);
                        break;
                    case 1:
                        Slime slime = new Slime();
                        slime.setOpponentId(i+1);
                        opponentList.add(slime);
                        break;
                    case 2:
                        Orc orc = new Orc();
                        orc.setOpponentId(i+1);
                        opponentList.add(orc);
                        break;
                    case 3:
                        Wolf wolf = new Wolf();
                        wolf.setOpponentId(i+1);
                        opponentList.add(wolf);
                        break;
                }
            }
            return opponentList;
        }

        public Weapon giveWeapon(){
            int randomType;
            Random random = new Random();
            randomType = random.nextInt(1,5);
            Random addAP = new Random();
            int additionalAttack = addAP.nextInt(10,21);
            Weapon[] listt = new Weapon[1];
            switch(randomType){
                case 0:
                    Sword sword = new Sword();
                    sword.setAdditionalAttack(additionalAttack);
                    listt[0] = sword;
                    break;
                case 1:
                    Spear spear = new Spear();
                    spear.setAdditionalAttack(additionalAttack);
                    listt[0] = spear;
                    break;
                case 2:
                    Bow bow = new Bow();
                    bow.setAdditionalAttack(additionalAttack);
                    listt[0] = bow;
                    break;

                default:

                    //exception için kullanılır




            }

            return listt[0];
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
                        hunter.setWeapon(giveWeapon());
                        humanArrayList.add(hunter);
                        System.out.println("hunter created");

                        break;
                    case 1:
                        Knight knight = new Knight();
                        knight.setName(charName);
                        knight.setWeapon(giveWeapon());
                        humanArrayList.add(knight);
                        System.out.println("knight created");
                        break;
                    case 2:
                        Squire squire = new Squire();
                        squire.setName(charName);
                        squire.setWeapon(giveWeapon());
                        humanArrayList.add(squire);
                        System.out.println("squire created");
                        break;
                    case 3:
                        Villager villager = new Villager();
                        villager.setName(charName);
                        villager.setWeapon(giveWeapon());
                        humanArrayList.add(villager);
                        System.out.println("villager created");
                        break;
                    default:
                        //exception için kullanılır




                }

            }
            return humanArrayList;
        }



    }

}

