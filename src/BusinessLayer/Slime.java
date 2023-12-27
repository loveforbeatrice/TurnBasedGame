package BusinessLayer;

public class Slime extends Opponent{

    public Slime() {
        super();
    }

    public  void special(Human<Weapon> HumanBeingAttacked, Turn turn){
        if(HumanBeingAttacked.isGuard()){
            HumanBeingAttacked.setPoint((int)(HumanBeingAttacked.getPoint()-getAttack()*0.25));
            double pointBeforeAddition = getPoint() + getAttack()*0.25;
            normalTurn(turn);
            if (pointBeforeAddition>MAXPOINTSFOROPPONENTS){
                setPoint(MAXPOINTSFOROPPONENTS);

            }
            else {
                setPoint((int) pointBeforeAddition);
            }
        }
            else{
                normalTurn(turn);
            HumanBeingAttacked.setPoint(HumanBeingAttacked.getPoint()-getAttack());
            double pointBeforeAddition = getPoint() + getAttack();
            if (pointBeforeAddition>MAXPOINTSFOROPPONENTS){
                setPoint(MAXPOINTSFOROPPONENTS);
            }
            else {
                setPoint((int) pointBeforeAddition);
            }
        }
    }



}
