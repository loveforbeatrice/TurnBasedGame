package BusinessLayer;
import java.util.Random;
public abstract class Opponent extends Member{
    private int opponentId;
    private final String type = "opponent";
    private int point;
    private boolean isSkipped;
    private int attack;
    private boolean guard=false;

    public boolean isSkipped() {
        return isSkipped;
    }
    private int speed;

    public int getOpponentId() {
        return opponentId;
    }

    public void setOpponentId(int opponentId) {
        this.opponentId = opponentId;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setSkipped(boolean skipped) {
        isSkipped = skipped;
    }





    public final int MAXPOINTSFOROPPONENTS = 150;

public Opponent(){
        point = RandomPointsAssignment();
        speed = RandomSpeedAssignment();
        attack = RandomAttackAssignment();

    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return
                "Id= " + this.getOpponentId() +
                " Type= "+ this.getType()+
                ", point= " + this.getPoint() +
                ", attack= " + this.getAttack() +
                ", speed= " + this.getSpeed()+
                "\n";
    }

    public Opponent(Opponent opponent){
        this.opponentId=opponent.opponentId;
        this.isSkipped=opponent.isSkipped;
        this.point=opponent.point;
        this.attack=opponent.attack;
        this.speed = opponent.speed;
        this.guard = opponent.guard;
    }

    public void setGuard(boolean guard) {
        this.guard = guard;
    }


    public int RandomPointsAssignment(){
        Random random = new Random();
        return random.nextInt(50,150);

    }
    public int RandomSpeedAssignment(){
        Random random = new Random();
        return random.nextInt(91);
    }

    public int RandomAttackAssignment(){
        Random random = new Random();
        return random.nextInt(5,25);
    }
    public void specialAttack(Human<Weapon> humanBeingAttacked ,Turn turn){
        this.special(humanBeingAttacked,turn);

    }
    public abstract void special(Human<Weapon> HumanBeingAttack,Turn turn);


    public void attack(Human<Weapon> target, double modifier){
        if (target.isGuard() ){
            target.setPoint((int)(target.getPoint()-this.attack*0.25*modifier));
        }
        else{
            target.setPoint((int)(target.getPoint()-this.attack*modifier));
        }

    }


    //ödevde special güçlerin kendi adları var direkt bütün oppponent sınıfları için ayrı isimlerle yazıyorum
    //public abstract void special(Human HumanBeingAttacked);

    public boolean isGuard() {
        return guard;
    }
    public void guard(){
        this.guard=true;
    }




    public int getAttack() {
        return attack;
    }

    public int getPoint(){
        return point;
    }

    public void setPoint(int point){
        this.point = point;
    }


}
