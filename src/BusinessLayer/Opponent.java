package BusinessLayer;
import java.util.Random;
public abstract class Opponent extends Member{
    private int point;
    private int attack;
    private int speed;
    private boolean guard=false;
    private Turn turn;

    public final int MAXPOINTSFOROPPONENTS = 150;

public Opponent(Turn turn){
        point = RandomPointsAssignment();
        speed = RandomSpeedAssignment();
        attack = RandomAttackAssignment();
        this.turn=turn;

    }
    private int opponentId;
    public int RandomPointsAssignment(){
        Random random = new Random();
        return random.nextInt(50,150);

    };
    public int RandomSpeedAssignment(){
        Random random = new Random();
        return random.nextInt(91);
    };
    public int RandomAttackAssignment(){
        Random random = new Random();
        return random.nextInt(5,25);
    }
    public void specialAttack(Human humanBeingAttack ){
        this.special(humanBeingAttack);

    }
    public abstract void special(Human HumanBeingAttack);


    public void attack(Human target){
        if (target.isGuard() ){
            target.setPoint((int)(target.getPoint()-this.attack*0.25));
        }
        else{
            target.setPoint((int)(target.getPoint()-this.attack));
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

    public Turn getTurn() {
        return turn;
    }
}
