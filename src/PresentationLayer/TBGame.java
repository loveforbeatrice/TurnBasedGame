package PresentationLayer;
import java.sql.SQLOutput;
import java.util.Scanner;
import BusinessLayer.*;
import BusinessLayer.Opponent;
import java.util.LinkedList;
import java.util.Queue;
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


        int opponentBeingAttack;
        public void startGame(){
            TBGame tb = new TBGame();
            TBGame.Initializer initializer = tb.new Initializer();
            ArrayList<Opponent> oplist = initializer.createOpponents();
            System.out.println(oplist);
            ArrayList< Human > humlist = initializer.createHumans();
            System.out.println(humlist);
            Queue<Turn> queue=createQueue(oplist,humlist);
            //-----------------------------------
            Member member=findTurnMember(queue.peek(),oplist,humlist);
            System.out.println(member.toString());
            System.out.println("The battle starts. ");

            if(member.getType().equals("opponent")){
                System.out.println("here");
                opponentTurn((Opponent) member);
            }else if(member.getType().equals("human")){
                System.out.println("there");
                humanTurn();
                humanSelection();
                if(humanSelection()==2){
                    System.out.println(queue);
                    System.out.println(queue.peek().getOwnerIdOrName());
                    weaponSelection((Human)member);
                }else{
                    System.out.println("member no match");
                }

                determineOpponent(oplist);
                printTurnResults();

            }
            }

        public  Queue<Turn> createQueue(ArrayList<Opponent> oplist,ArrayList< Human > humlist){
          Queue<Turn> queue = new LinkedList<>();
            for (Opponent element : oplist)
                { Turn turn= new Turn(String.valueOf(element.getOpponentId()).trim());
                queue.add(turn);
            }
            for (Human element : humlist) {
                Turn turn= new Turn(String.valueOf(element.getName()));
                queue.add(turn);
            }
return queue;
    }
        public Member findTurnMember(Turn turn, ArrayList<Opponent> oplist, ArrayList<Human> humlist) {
            if (turn.getOwnerIdOrName() == null) {

                return null;
            }

            for (int i = 0; i < oplist.size(); i++) {
                Opponent op = oplist.get(i);
                if (turn.getOwnerIdOrName().trim().equals(String.valueOf(op.getOpponentId()).trim())) {
                    return op;
                }
            }

            for (int i = 0; i < humlist.size(); i++) {
                Human hmn = humlist.get(i);
                if (turn.getOwnerIdOrName().trim().equals(hmn.getName().trim())) {
                    return hmn;
                }
            }

            return null;
        }





        //parametre olarak sırda bulunan opponenti almalı
        public void opponentTurn(Opponent opponent){
            System.out.println("Opponent turn");
            System.out.println("Opponent"+opponent.getOpponentId()+" attacks and deals damage: ");
        }

        public void humanTurn(){
            System.out.println("""
                [1] Punch
                [2] Attack with weapon
                [3] Guard
                [4] Special Action
                [5] Run
                Please select your action:
                            """);

        }

            public int humanSelection(){
                Scanner scanner = new Scanner(System.in);
                int humanSelect = scanner.nextInt();

                return humanSelect;
            }


            // if humanSelect == 2 do this
            //burada parametre olan human şuan sırayı elinde tutan human olmalı
            public int weaponSelection(Human human){
                if (human == null) {
                    System.out.println("Human is null, cannot select weapon.");
                    return -1; // veya başka bir değer döndürebilirsin
                }

                switch(human.getWeapon().getWeaponType()){
                    case "Bow":
                        System.out.println("[1] Single arrow attack");
                        System.out.println("[2] Two arrows attack");
                        break;
                    case "Sword":
                        System.out.println("[1] Slash");
                        System.out.println("[2] Stab");
                        break;
                    case "Spear":
                        System.out.println("[1] Stab");
                        System.out.println("[1] Thrown");
                        break;
                    default:

                }
                Scanner scanner = new Scanner(System.in);
                int weaponSelect = scanner.nextInt();

                return weaponSelect;
            }

            public Opponent determineOpponent(ArrayList<Opponent> oplist){
            //şu nulla dikkat
                Opponent determinedOp = null;
                Scanner scanner = new Scanner(System.in);
                System.out.println("Select an opponent");
                int opponentIdSelect = scanner.nextInt();
                for(int i=0; i<oplist.size();i++){
                    int idcheck = oplist.get(i).getOpponentId();
                    if(opponentIdSelect==idcheck){
                        determinedOp=oplist.get(i);
                    }
                }
                opponentBeingAttack=determinedOp.getOpponentId();
                return determinedOp;
            }

            public void printTurnResults(){
               //önce şuanki sırada olan humanı koymak lazım ismen
                String mustbeaName = "atack yapan human namei";
                int damage = 12432;
                //bu damage vurulan damage ile değiştirilecek.
                System.out.println(mustbeaName+"attacks "+ "Opponent"+opponentBeingAttack+"damage" +damage);
            }





}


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
            randomType = random.nextInt(0,3);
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
                randomType = random.nextInt(0,4);
                Scanner scanner = new Scanner(System.in);
                System.out.println("Enter name for your character "+ (i+1)+ " " );
                charName=scanner.nextLine(); //Exceptiona tabii olmalı ama bir kere kontrol mümkün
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
 //   public void qu
}

