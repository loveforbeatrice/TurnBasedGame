package BusinessLayer;

public class Slime extends Opponent{

    public Slime(Turn turn) {
        super(turn);
    }

    public  void special(Human HumanBeingAttacked){
        if(HumanBeingAttacked.isGuard()){
            HumanBeingAttacked.setPoint((int)(HumanBeingAttacked.getPoint()-getAttack()*0.25));
            double pointBeforeAddition = getPoint() + getAttack()*0.25;
            if (pointBeforeAddition>MAXPOINTSFOROPPONENTS){
                setPoint(MAXPOINTSFOROPPONENTS);

            }
            else {
                setPoint((int) pointBeforeAddition);
            }
        }
            else{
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
