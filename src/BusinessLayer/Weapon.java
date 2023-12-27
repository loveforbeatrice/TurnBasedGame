package BusinessLayer;
import java.util.Random;

public abstract class Weapon {

    private int additionalAttack;
     Weapon() {
        Random random = new Random();
        additionalAttack = random.nextInt(11)+10;
    }
    public abstract double attackType1(Turn turn);
    public abstract double attackType2(Turn turn);
    public int getAdditionalAttack() {
        return additionalAttack;
    }
    public void skipNextTurn(Turn turn){
        turn.getAttackModifier().setSpecialAttack(2);}
    public void normalTurn(Turn turn){
        turn.getAttackModifier().setSpecialAttack(1);


    }
}
