package BusinessLayer;

public class Hunter extends Human {

    public Hunter(Turn turn) {
        super(turn);
    }

    public void attackWithWeapon(Opponent opponent, Weapon weapon, int input) {
        if (input == 1) {
            opponent.setPoint(opponent.getPoint() - (getAttack() + weapon.getAdditionalAttack()) * weapon.attackType1(this)); // buraya this yazdım attack yapan humanı işaret etmek için yoksa parametre boş kalıyor.
        } else if (input == 2) {
            opponent.setPoint(opponent.getPoint() - (getAttack() + weapon.getAdditionalAttack()) * weapon.attackType2(this));
        }
    }

    //stamina durumuna bakamadık tam (Serkan sanırım 0 dedi)
    //burada da ilk 0.5 vurup sonraki turn dönünce onun hemen ardından bir turn daha alıyor.

    public void specialAction(Opponent OpponentThatHumanIsAttacking) {
        if(OpponentThatHumanIsAttacking.isGuard()){
            OpponentThatHumanIsAttacking.setPoint((int)(OpponentThatHumanIsAttacking.getPoint()-(0.5*getAttack())*0.25));
                getTurn().getAttackModifier().specialMemberAttack(5);
            }
            else{
            OpponentThatHumanIsAttacking.setPoint((int)(OpponentThatHumanIsAttacking.getPoint()-getAttack()*0.5));
                getTurn().getAttackModifier().specialMemberAttack(5);
            }
    }

}
