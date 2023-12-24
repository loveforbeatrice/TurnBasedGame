package BusinessLayer;
import java.util.Random;
public abstract class Human<W extends Weapon>  extends Member implements ICharacter<W> {
    private W weapon;
    private double point;
    private double attack;
    private double speed;
    private String name;
    private double stamina = 10;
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
    public double RandomPointsAssignment() {
        Random random = new Random();
        return random.nextInt(51) + 100;
    }

    @Override
    public double RandomSpeedAssignment() {
        Random random = new Random();
        return random.nextInt(81) + 10;
    }

    @Override
    public double RandomAttackAssignment() {
        Random random = new Random();
        return random.nextInt(21) + 20;
    }

    public void setPoint(double point) {
        this.point = point;

    }

    public double getPoint() {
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

    public double getStamina(){
        return stamina;
    }
    public void setStamina(double stamina){
        this.stamina = stamina;

    }

    public Turn getTurn() {
        return turn;
    }

    public double getAttack() {
        return attack;
    }


}
