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


    public static ArrayList<Opponent> getOpponentList() {
        return opponentList;
    }

    public TBGame() {


    }
    public int usersInput(){
        Scanner scanner = new Scanner(System.in);
        return scanner.nextInt();
    }
    //May e changed to private but I don't think this is a helper class
    public class Menu {

        int opponentBeingAttack;

        public void startGame() {
            Scanner scanner = new Scanner(System.in);
            System.out.println(" ");
            System.out.println("Enter number of humans: ");

            Queue<Turn> queue = getQueueFromStartGame();
            //-----------------------------------
            getHumlist();
            ArrayList<Human> humanList = getHumlist();
            ArrayList<Opponent> opponentList = getOplist();

            System.out.println("en üst");
            System.out.println("queue "+queue.peek().getOwnerIdOrName());
            Member member = findTurnMember(queue.peek(), opponentList, humanList);
            System.out.println(member.toString());
            System.out.println("The battle starts. ");

            if (member.getGeneralType().equals("opponent")) {
                opponentTurn((Opponent) member);
                opponentAttack((Opponent) member);

            } else if (member.getGeneralType().equals("human")) {
                humanTurn();
                humanSelection();
                if (humanSelection() == 2) {
                    System.out.println(queue);
                    System.out.println(queue.peek().getOwnerIdOrName());
                    weaponSelection((Human) member);
                } else {
                    System.out.println("member no match");
                }

                determineOpponent(getOplist());
                printTurnResults();

            }
        }


        public Queue<Turn> getQueueFromStartGame() {
            return createQueue(getOplist(), getHumlist());
        }


        public ArrayList<Opponent> getOplist() {

            TBGame tb = new TBGame();
            TBGame.Initializer initializer = tb.new Initializer();
            ArrayList<Opponent> oplist = initializer.createOpponents();
            return oplist;
        }


        public ArrayList<Human> getHumlist() {

            TBGame tb = new TBGame();
            TBGame.Initializer initializer = tb.new Initializer();
            System.out.println("çalışıyor");
            ArrayList<Human> humlist = initializer.createHumans();
            return humlist;
        }


        public Queue<Turn> createQueue(ArrayList<Opponent> oplist, ArrayList<Human> humlist) {
            Queue<Turn> queue = new LinkedList<>();
            ArrayList<Member> anonimList = new ArrayList<>();
            anonimList.addAll(oplist);
            anonimList.addAll(humlist);
            System.out.println("crt qq");
            int count=-1;
            int index=0;
            Member maxMember = anonimList.get(0);
            while (!anonimList.isEmpty()) {
                System.out.println(anonimList.size());
                for (Member member : anonimList) {
                    count++;
                    if (member.getSpeed() >= maxMember.getSpeed()) {
                        maxMember = member;
                        index = count;
                    }

                }

                count=-1;
                System.out.println(maxMember.getSpeed());

                queue.add(new Turn(maxMember.getIdOrName()));
                anonimList.remove(index);
                if(!anonimList.isEmpty()){
                 maxMember = anonimList.get(0);}
            }
            System.out.println(queue.peek().toString());
            return queue;
        }

      /*


            int maxValue = 0;
            String idOrName = "kjbjk";
            int index=0;
            while (!anonimList.isEmpty()) {
                System.out.println(anonimList.size());
                for (int i = 0; i <anonimList.size()
                        ; i++) {
                    index=i;

                    if (maxValue < anonimList.get(i).getSpeed()) {
                        maxValue = anonimList.get(i).getSpeed();
                        idOrName = anonimList.get(i).getIdOrName();



                                            }

                    System.out.println("-----------------------------");
                } System.out.println("id name"+ idOrName);
                System.out.println("max"+maxValue);
                queue.add(new Turn(idOrName));
                anonimList.remove(index);
                index=0;
                maxValue=0;
                System.out.println("++++++++++++++++++++++++++++++");
            }
            System.out.println("queue peek"+queue.peek().toString());
            return queue;
        }

*/
        public Member findTurnMember(Turn turn, ArrayList<Opponent> oplist, ArrayList<Human> humlist) {
            System.out.println("1");
            for (int i = 0; i < oplist.size(); i++) {
                System.out.println("2");
                Opponent op = oplist.get(i);
                if (turn.getOwnerIdOrName().trim().equals(String.valueOf(op.getOpponentId()).trim())) {
                    System.out.println("3");
                    return op;
                }
            }
            System.out.println("humlist size"+ humlist.size());
            for (int i = 0; i < humlist.size(); i++) {
                System.out.println("4");
                Human hmn = humlist.get(i);
                if (turn.getOwnerIdOrName().trim().equals(hmn.getName().trim())) {
                    System.out.println("5");
                    return hmn;
                }
            }
            System.out.println("6");
            return null;
        }

        //This method should take the Opponent which has the current turn as parameter
        public void opponentTurn(Opponent opponent) {
            System.out.println("Opponent turn");
            System.out.println("Opponent" + opponent.getOpponentId() + " attacks and deals damage: ");
        }


        public void opponentAttack(Opponent member) {
            int opAttackSelection;
            Random random = new Random();
            opAttackSelection = random.nextInt(1, 4);
            switch (opAttackSelection) {
                case 1:
                    member.attack(humanBeingAttacked(), getQueueFromStartGame().peek().getAttackModifier());
                    break;
                case 2:
                    member.guard();
                    break;
                case 3:
                    member.special(humanBeingAttacked(), getQueueFromStartGame().peek());
                    break;
            }
        }


        public Human humanBeingAttacked() {
            ArrayList<Human> currentList = getHumlist();
            int bound = currentList.size();
            Random random = new Random();
            int randomNumber = random.nextInt(bound);
            return currentList.get(randomNumber);

        }


        public void humanTurn() {

            System.out.println("""
                    [1] Punch
                    [2] Attack with weapon
                    [3] Guard
                    [4] Special Action
                    [5] Run
                    Please select your action:
                         """);

        }


        public int humanSelection() {

            Scanner scanner = new Scanner(System.in);
            int humanSelect = scanner.nextInt();
            return humanSelect;
        }


        // if humanSelect == 2 do this
        //This method should take the Human which has the current turn as parameter
        public int weaponSelection(Human human) {
            if (human == null) {
                System.out.println("Human is null, cannot select weapon.");
                return -1; // veya başka bir değer döndürebilirsin
            }

            switch (human.getWeapon().getWeaponType()) {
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

        public Opponent determineOpponent(ArrayList<Opponent> oplist) {
            //This null can be quite detrimental if not handled properly.
            Opponent determinedOp = null;
            Scanner scanner = new Scanner(System.in);
            System.out.println("Select an opponent");
            int opponentIdSelect = scanner.nextInt();
            for (int i = 0; i < oplist.size(); i++) {
                int idcheck = oplist.get(i).getOpponentId();
                if (opponentIdSelect == idcheck) {
                    determinedOp = oplist.get(i);
                }
            }
            opponentBeingAttack = determinedOp.getOpponentId();
            return determinedOp;
        }

        //This method is quite undone and should be checked
        public void printTurnResults() {
            //önce şuanki sırada olan humanı koymak lazım ismen
            String mustbeaName = "atack yapan human namei";
            int damage = 12432;
            //bu damage vurulan damage ile değiştirilecek.
            System.out.println(mustbeaName + "attacks " + "Opponent" + opponentBeingAttack + "damage" + damage);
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
            Weapon[] WeaponList = new Weapon[1];
            switch(randomType){
                case 0:
                    Sword sword = new Sword();
                    sword.setAdditionalAttack(additionalAttack);
                    WeaponList[0] = sword;
                    break;
                case 1:
                    Spear spear = new Spear();
                    spear.setAdditionalAttack(additionalAttack);
                    WeaponList[0] = spear;
                    break;
                case 2:
                    Bow bow = new Bow();
                    bow.setAdditionalAttack(additionalAttack);
                    WeaponList[0] = bow;
                    break;

                default:

                    //İt's said to be left for exception handling but frankly I don't get it

            }

            return WeaponList[0];
        }


        public ArrayList<Human> createHumans(){

            ArrayList<Human> humanArrayList = new ArrayList<>();
            ArrayList<String> namesArrayList = new ArrayList<>();
            int randomType;
            String charName;
            int input=usersInput();
            for(int i = 0;i< input;i++){

                Random random = new Random();
                randomType = random.nextInt(0,4);
                Scanner scanner = new Scanner(System.in);
                while (true){
                    try{
                        System.out.println("Enter name for your character: "+ (i+1) + " " );
                        charName=scanner.nextLine();
                        if (namesArrayList.contains(charName)){
                            throw new NotAUniqueNameException();
                        } else {
                            namesArrayList.add(charName);
                            break;
                        }
                    }
                    catch (NotAUniqueNameException e){
                        System.out.println("This name already exists!");
                        System.out.println("Please enter a name that is not entered before.");
                    }
                }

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



