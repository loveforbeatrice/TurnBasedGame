package BusinessLayer;
import java.util.Random;
public abstract class Human<W extends Weapon>  extends Member implements ICharacter<W> {
    private final String type = "human";
    private final String generalType = "human";
    private W weapon;
    private int point;
    private int attack;
    private String job;
    private boolean isSkip;
    public String getName() {
        return name;
    }
    private String name;
    private int stamina = 10;
    private boolean guard = false;
    private int reduceStamina;

    public Human(String name) {
        super.setIdOrName(name);
        point = RandomPointsAssignment();
        setSpeed(RandomSpeedAssignment());
        attack = RandomAttackAssignment();
    }

    @Override
    public int RandomPointsAssignment() {
        Random random = new Random();
        return random.nextInt(100, 151);
    }

    @Override
    public int RandomSpeedAssignment() {
        Random random = new Random();
        return random.nextInt(10,100);
    }

    @Override
    public int RandomAttackAssignment() {
        Random random = new Random();
        return random.nextInt(20,41);
    }

    @Override
    public void run() {}

    @Override
    public void punch() {
        reduceStamina=1;
    }

    public void specialAction(Opponent OpponentThatHumanIsAttacking,Turn turn) {

    }
    public void guard(){
        this.guard=true;
        reduceStamina=-3;
    }
    public <W extends Weapon> void attackWithWeapon(Opponent opponent,W  weapon,double modifier, int input ){
        if(input==1) {
            opponent.setPoint((int)(opponent.getPoint() - (attack + weapon.getAdditionalAttack()) * weapon.attackType1()));
        }else if(input==2){
            opponent.setPoint((int)(opponent.getPoint() - (attack + weapon.getAdditionalAttack()) * weapon.attackType2()));
        }
    }

    public boolean isGuard() {
        return guard;
    }

    @Override
    public String toString() {
        return
                " name= " + this.getName() +
                        ", job='" + this.getJob() + '\'' +
                        " point= " + this.getPoint() +
                        ", stamina=" + this.getStamina() +
                        ", attack=" + this.getAttack() +
                        ", speed=" + this.getSpeed() +
                        this.getWeapon().toString()+
                        "\n";
    }

    public int getStamina(){
        return stamina;
    }
    public void setStamina(int stamina){this.stamina = stamina;}
    public int getAttack() {return attack;}
    public int getReducedStamina() {return reduceStamina;}
    public void setWeapon(W weapon) {this.weapon = weapon;}
    public String getGeneralType() {return generalType;}
    public void setPoint(int point) {this.point = point;}
    public int getPoint() {
        return point;
    }
    public Weapon getWeapon() {
        return weapon;
    }
    public String getJob() {
        return job;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getType() {
        return type;
    }
}
