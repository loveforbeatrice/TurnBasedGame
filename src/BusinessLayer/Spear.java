package BusinessLayer;

import java.util.Random;

public class Spear extends Weapon {

    private final String weaponType = "Spear";

    public Spear(){super();}

 private int reduceStamina;
    public double attackType1(){

        reduceStamina=2;
        return 1.1;
        //return 1.1;
        
    }

    @Override
    public String getWeaponType() {
        return weaponType;
    }

    public double attackType2(){

        reduceStamina=2;

        return 2;
    }
    // turnü atlayıp atlamıcağımızı belirtecek

    public int getReducedStamina() {
        return reduceStamina;
    }
}
