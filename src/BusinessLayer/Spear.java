package BusinessLayer;

import java.util.Random;

public class Spear extends Weapon {

    private final String weaponType = "Spear";
    private int reduceStamina;


    public Spear(){super();}

    public double attackType1(){

        reduceStamina=2;
        return 1.1;
        //return 1.1;

    }

    public double attackType2(){

        reduceStamina=2;

        return 2;
    }
    @Override
    public String getWeaponType() {
        return weaponType;
    }
    // turnü atlayıp atlamıcağımızı belirtecek
    public int getReducedStamina() {
        return reduceStamina;
    }
}
