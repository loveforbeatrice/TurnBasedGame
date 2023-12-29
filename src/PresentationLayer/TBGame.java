package PresentationLayer;
import java.sql.SQLOutput;
import java.util.*;

import BusinessLayer.*;
import BusinessLayer.Opponent;


public class TBGame {
    static ArrayList<Opponent> opponentList;
    //queue
    private ArrayList<Opponent> opponenArraytList ;
    private ArrayList<Human> humanArrayList ;
    Menu menu;


    public static ArrayList<Opponent> getOpponentList() {
        return opponentList;
    }

    public TBGame() {
        menu=new Menu();

        Initializer init= new Initializer();
        opponenArraytList=init.createOpponents();
        menu.displayOpponent(opponenArraytList);
        humanArrayList=init.createHumans();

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

            Queue<Turn> queue = getQueueFromStartGame(opponenArraytList,humanArrayList);
            Member member = findTurnMember(queue.peek(), opponenArraytList, humanArrayList);
            System.out.println("The battle starts. ");
            if(member.getGeneralType()=="human"){
                System.out.println(queue.peek().getOwnerIdOrName()+"'s Turn!");
            }
            if (member.getGeneralType().equals("opponent")) {
                opponentAttack((Opponent) member);
                opponentTurn((Opponent) member);
            } else if (member.getGeneralType().equals("human")) {
                humanChoiceMenu();
                int humanSelection = humanSelection();
                determineAttack(humanSelection, (Human)member);
                determineOpponent(opponenArraytList);

                printTurnResults();

            }
        }
        public void displayOpponent(ArrayList<Opponent> opponentList){
            for (Opponent element:opponentList
                 ) {
                System.out.println(element.toString());

            }

        }

        public Queue<Turn> getQueueFromStartGame(ArrayList<Opponent> opponents,ArrayList<Human>humans) {
            return createQueue(opponents, humans);
        }



        public Queue<Turn> createQueue(ArrayList<Opponent> oplist, ArrayList<Human> humlist) {
            Queue<Turn> queue = new LinkedList<>();
            ArrayList<Member> anonimList = new ArrayList<>();
            anonimList.addAll(oplist);
            anonimList.addAll(humlist);

            int count=-1;
            int index=0;
            Member maxMember = anonimList.get(0);
            while (!anonimList.isEmpty()) {

                for (Member member : anonimList) {

                    count++;
                    if (member.getSpeed() >= maxMember.getSpeed()) {
                        maxMember = member;
                        index = count;
                    }

                }

                count=-1;


                queue.add(new Turn(maxMember.getIdOrName()));
                anonimList.remove(index);
                if(!anonimList.isEmpty()){
                 maxMember = anonimList.get(0);}
            }

            return queue;
        }

        public Member findTurnMember(Turn turn, ArrayList<Opponent> oplist, ArrayList<Human> humlist) {

            for (int i = 0; i < oplist.size(); i++) {

                Opponent op = oplist.get(i);


                if (turn.getOwnerIdOrName().trim().equals(String.valueOf(op.getOpponentId()).trim())) {
                    System.out.println("op bulundu");
                    return op;
                }
            }

            for (int i = 0; i < humlist.size(); i++) {

                Human hmn = humlist.get(i);

                if (turn.getOwnerIdOrName().trim().equals(hmn.getName().trim())) {
                    System.out.println("human bulundu");
                    return hmn;
                }
            }
            System.out.println("null return ediliyo");
            return null;
        }

        //This method should take the Opponent which has the current turn as parameter
        public void opponentTurn(Opponent opponent) {
            System.out.println("Opponent turn");
            System.out.println("Opponent" + opponent.getOpponentId() + " attacks and deals damage: ");
        }



        public void determineAttack(int humanSelection, Human member){

            switch(humanSelection){
                case 1:
                    //punch
                    break;
                case 2:
                    weaponAttackTypeSelection((Human) member);//returns 1 or 2
                    //then attack with weapon
                    break;
                case 3:
                    // guard
                    break;
                case 4:
                    //special action
                    break;
                case 5:
                    //run
                    break;

            }

        }
        public void opponentAttack(Opponent member) {
            int opAttackSelection;
            Random random = new Random();
            opAttackSelection = random.nextInt(1, 4);
            switch (opAttackSelection) {
                case 1:
                    member.attack(humanBeingAttacked(), getQueueFromStartGame(opponenArraytList,humanArrayList).peek().getAttackModifier());
                    break;
                case 2:
                    member.guard();
                    break;
                case 3:
                    member.special(humanBeingAttacked(), getQueueFromStartGame(opponenArraytList,humanArrayList).peek());
                    break;
            }
        }


        public Human humanBeingAttacked() {
            ArrayList<Human> currentList = humanArrayList;
            int bound = currentList.size();
            Random random = new Random();
            int randomNumber = random.nextInt(bound);
            return currentList.get(randomNumber);

        }


        public void humanChoiceMenu() {

            System.out.println("""
                    [1] Punch
                    [2] Attack with weapon
                    [3] Guard
                    [4] Special Action
                    [5] Run
                    
                         """);

        }


        public int humanSelection() {
            Scanner scanner = new Scanner(System.in);
            int humanSelect;

            while (true) {
                try {
                    System.out.println("Please select your action (1-5): ");
                    humanSelect = scanner.nextInt();

                    if (humanSelect >= 1 && humanSelect <= 5) {
                        break; // get out of while loop
                    } else {
                        System.out.println("Invalid selection! Type and enter only 1-5 to select action");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Please enter a number.");
                    scanner.nextLine();
                }
            }

            return humanSelect;
        }



        // if humanSelect == 2 do this
        //This method should take the Human which has the current turn as parameter
        public int weaponAttackTypeSelection(Human human) {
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
                    System.out.println("[2] Thrown");
                    break;
                default:

            }

            Scanner scanner = new Scanner(System.in);
            int weaponSelect = scanner.nextInt();

            return weaponSelect;
        }

        public Opponent determineOpponent(ArrayList<Opponent> oplist) {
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
            try {
                if (determinedOp == null) {
                    throw new NullPointerException("Opponent not found!");
                }
                opponentBeingAttack = determinedOp.getOpponentId();
            } catch (NullPointerException e) {
                System.out.println("Opponent not found! Please select a valid opponent.");
                return determineOpponent(oplist); // Tekrar fonksiyonu çağır
            }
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
    }public void humanturn(){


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
                        Goblin goblin = new Goblin(i+1);

                        opponentList.add(goblin);
                        break;
                    case 1:
                        Slime slime = new Slime(i+1);

                        opponentList.add(slime);
                        break;
                    case 2:
                        Orc orc = new Orc(i+1);

                        opponentList.add(orc);
                        break;
                    case 3:
                        Wolf wolf = new Wolf(i+1);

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
            System.out.println("Enter number of humans");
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
                        charName=scanner.next();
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
                        Hunter hunter = new Hunter(charName);
                        hunter.setName(charName);
                        hunter.setWeapon(giveWeapon());
                        humanArrayList.add(hunter);
                        System.out.println("state"+(i+1)+" "+hunter.toString());

                        break;
                    case 1:
                        Knight knight = new Knight(charName);
                        knight.setName(charName);
                        knight.setWeapon(giveWeapon());
                        humanArrayList.add(knight);
                        System.out.println("state"+(i+1)+" "+knight.toString());
                        break;
                    case 2:
                        Squire squire = new Squire(charName);
                        squire.setName(charName);
                        squire.setWeapon(giveWeapon());
                        humanArrayList.add(squire);
                        System.out.println("state"+(i+1)+" "+squire.toString());
                        break;
                    case 3:
                        Villager villager = new Villager(charName);
                        villager.setName(charName);
                        villager.setWeapon(giveWeapon());
                        humanArrayList.add(villager);
                        System.out.println("state"+(i+1)+" "+villager.toString());
                        break;
                    default:
                        //exception için kullanılır



                }
                System.out.println();
            }
            return humanArrayList;
        }

    }


}



