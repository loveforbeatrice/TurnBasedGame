package BusinessLayer;

public class Squire extends Human{

    public Squire(Turn turn) {
        super(turn);
    }

    @Override
    public void attackWithWeapon(Opponent opponent, Weapon weapon, int input) {
        if (input == 1) {
            opponent.setPoint(opponent.getPoint() - (getAttack() + weapon.getAdditionalAttack()) * weapon.attackType1(this)); // buraya this yazdım attack yapan humanı işaret etmek için yoksa parametre boş kalıyor.
        } else if (input == 2) {
            opponent.setPoint(opponent.getPoint() - (getAttack() + weapon.getAdditionalAttack()) * weapon.attackType2(this));
        }
    }


    public void specialAction(Opponent OpponentThatHumanIsAttacking) {
        if(OpponentThatHumanIsAttacking.isGuard()){
            OpponentThatHumanIsAttacking.setPoint((int)(OpponentThatHumanIsAttacking.getPoint()-(0.5*getAttack())*0.25));
            getTurn().getAttackModifier().specialMemberAttack(1);
            setStamina(10);
        }
        else{
            OpponentThatHumanIsAttacking.setPoint((int)(OpponentThatHumanIsAttacking.getPoint()-getAttack()*0.5));
            getTurn().getAttackModifier().specialMemberAttack(1);
            setStamina(10);

        }
    }
}
