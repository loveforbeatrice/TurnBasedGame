package BusinessLayer;
import java.util.Random;
public class Sword extends Weapon{

    private final String weaponType="Sword";

    public Sword(){
        super();
    }
    private int reduceStamina;
    public double attackType1(){
        //Slash
        reduceStamina=2;

        return 1;
    }

    @Override
    public String getWeaponType() {
        return weaponType;
    }

    public double attackType2(){
        //Stab
        reduceStamina=2;

        Random random=new Random();
        int chanceOfLosing=random.nextInt(4);
        if(chanceOfLosing==0){
            return 0;}
            else{
                return 2;
            }
    }

    public int getReducedStamina() {
        return reduceStamina;
    }
}
