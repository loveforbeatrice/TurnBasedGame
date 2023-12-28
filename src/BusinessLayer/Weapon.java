package BusinessLayer;
import java.util.Random;

public abstract class Weapon {
private final String weaponType = "weapon";
    private int additionalAttack;
     Weapon() {
        Random random = new Random();
        additionalAttack = random.nextInt(11)+10;
    }
    public abstract double attackType1();
    public abstract double attackType2();

    public String getWeaponType() {
        return weaponType;
    }

    public void setAdditionalAttack(int additionalAttack) {
        this.additionalAttack = additionalAttack;
    }

    @Override
    public String toString() {
        return " " + this.getWeaponType() + " with "+ getAdditionalAttack()+" attack.";
    }

    public int getAdditionalAttack() {
        return additionalAttack;
    }

    }

