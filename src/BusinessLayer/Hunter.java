package BusinessLayer;

public class Hunter extends Human<Weapon> {

    public Hunter() {
        super();
    }



    //stamina durumuna bakamadık tam (Serkan sanırım 0 dedi)
    //burada da ilk 0.5 vurup sonraki turn dönünce onun hemen ardından bir turn daha alıyor.

    public void specialAction(Opponent OpponentThatHumanIsAttacking) {
        if(OpponentThatHumanIsAttacking.isGuard()){
            OpponentThatHumanIsAttacking.setPoint((int)(OpponentThatHumanIsAttacking.getPoint()-(0.5*getAttack())*0.25));
                //getTurn().getAttackModifier().specialMemberAttack(5);
            }
            else{
            OpponentThatHumanIsAttacking.setPoint((int)(OpponentThatHumanIsAttacking.getPoint()-getAttack()*0.5));
                //getTurn().getAttackModifier().specialMemberAttack(5);
            }
    }

}
