package BusinessLayer;
import java.util.Random;
public abstract class Human<W extends Weapon>  extends Member implements ICharacter<W> {
    private W weapon;
    private int point;
    private int attack;
    private int speed;
    private String name;
    private int stamina = 10;
    private boolean guard = false;
    private Turn turn;

    public Human(Turn turn) {
        point = RandomPointsAssignment();
        speed = RandomSpeedAssignment();
        attack = RandomAttackAssignment();
        this.turn=turn;

    }

    @Override
    public void punch() {
    }

    @Override
    public void run() {

    }

    @Override
    public void specialAction() {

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

    public void setPoint(int point) {
        this.point = point;

    }

    public int getPoint() {
        return point;
    }


    public <W extends Weapon> void attackWithWeapon(Opponent opponent,W  weapon, int input ){
        if(input==1) {
            opponent.setPoint(opponent.getPoint() - (attack + weapon.getAdditionalAttack()) * weapon.attackType1(this)); // buraya this yazdım attack yapan humanı işaret etmek için yoksa parametre boş kalıyor.
        }else if(input==2){
            opponent.setPoint(opponent.getPoint() - (attack + weapon.getAdditionalAttack()) * weapon.attackType2(this));
        }
    }

    public boolean isGuard() {
        return guard;
    }
    public void guard(){
        this.guard=true;
    }

    public int getStamina(){
        return stamina;
    }
    public void setStamina(int stamina){
        this.stamina = stamina;

    }

    public Turn getTurn() {
        return turn;
    }

    public int getAttack() {
        return attack;
    }


}
