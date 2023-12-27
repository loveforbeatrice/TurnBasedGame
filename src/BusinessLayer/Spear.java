package BusinessLayer;

import java.util.Random;

public class Spear extends Human<Weapon> {
 private int reduceStamina;
    public double attackType1(Turn turn){
       normalTurn(turn);
        reduceStamina=2;
        return 1.1;
        //return 1.1;
        
    }
    public double attackType2(Turn turn){

        reduceStamina=2;
        skipNextTurn(turn);
        return 2;
    }
    // turnü atlayıp atlamıcağımızı belirtecek

    public int getReducedStamina() {
        return reduceStamina;
    }
}
