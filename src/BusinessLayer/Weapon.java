package BusinessLayer;
import java.util.Random;

public abstract class Weapon {

    private int additionalAttack;
    public void Weapon() {
        Random random = new Random();
        additionalAttack = random.nextInt(11)+10;
    }
    public abstract int attackType1(Human attacker);
    public abstract int attackType2(Human attacker);
    public int getAdditionalAttack() {
        return additionalAttack;
    }
}
