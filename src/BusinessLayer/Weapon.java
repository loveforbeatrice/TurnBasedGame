package BusinessLayer;
import java.util.Random;

public abstract class Weapon {

    private int additionalAttack;
    public void Weapon() {
        Random random = new Random();
        additionalAttack = random.nextInt(11)+10;
    }
    public abstract double attackType1(Human attacker);
    public abstract double attackType2(Human attacker);
    public int getAdditionalAttack() {
        return additionalAttack;
    }
}
