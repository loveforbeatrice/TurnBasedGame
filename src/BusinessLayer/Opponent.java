package BusinessLayer;
import java.util.Random;
public abstract class Opponent extends Member{
    private int id;
    private int point;

    private int attack;
    private int speed;
    private boolean guard=false;
    private Turn turn;

    public final int MAXPOINTSFOROPPONENTS = 150;

public Opponent(){
        point = RandomPointsAssignment();
        speed = RandomSpeedAssignment();
        attack = RandomAttackAssignment();

    }

    private int opponentId;
    public int RandomPointsAssignment(){
        Random random = new Random();
        return random.nextInt(50,150);

    }
    public int RandomSpeedAssignment(){
        Random random = new Random();
        return random.nextInt(91);
    }

    public void normalTurn(Turn turn){
        turn.getAttackModifier().setSpecialAttack(1);


    }
    public void skipNextTurn(Turn turn){
        turn.getAttackModifier().setSpecialAttack(2);


    }
    public void skipThisTurn(Turn turn) {
        turn.getAttackModifier().setSpecialAttack(3);
    }
    public void hitSlowlyThisTurn( Turn turn){
        turn.getAttackModifier().setSpecialAttack(4);
    }
    public int RandomAttackAssignment(){
        Random random = new Random();
        return random.nextInt(5,25);
    }
    public void specialAttack(Human<Weapon> humanBeingAttacked ,Turn turn){
        this.special(humanBeingAttacked,turn);

    }
    public abstract void special(Human<Weapon> HumanBeingAttack,Turn turn);


    public void attack(Human<Weapon> target){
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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
