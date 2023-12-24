package BusinessLayer;

import java.util.Random;

public class Spear extends Weapon {

    public int attackType1(Human attacker){
        //Stab
        attacker.setStamina(attacker.getStamina()-2);
        attacker.getTurn().getAttackModifier().setSpecialAttack(1);
        return 9999;
        //return 1.1;
    }
    public int attackType2(Human attacker){
        //Throw
        attacker.setStamina(attacker.getStamina()-1);
        attacker.getTurn().getAttackModifier().setSpecialAttack(2);
        return 2;
    }
    // turnü atlayıp atlamıcağımızı belirtecek

}
