package BusinessLayer;

public class Bow extends Weapon{

    public double attackType1(Human attacker){
        //Single Arrow
        attacker.setStamina(attacker.getStamina()-1);
        attacker.getTurn().getAttackModifier().setSpecialAttack(1);
        return 0.8;
    }
    public double attackType2(Human attacker){
        //Double Arrow
        attacker.setStamina(attacker.getStamina()-3);
        attacker.getTurn().getAttackModifier().setSpecialAttack(2);
        return 2.5;
    }

}
