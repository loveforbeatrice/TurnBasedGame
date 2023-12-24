package BusinessLayer;

public class AttackModifier {
    private int specialAttack;
    private int specialMemberAttack;
    AttackModifier(){
        specialAttack=1;
        specialMemberAttack=1;
    }

    public int getSpecialAttack() {
        return specialAttack;
    }

    public int getSpecialHumanAttack() {
        return specialMemberAttack;
    }

    public void setSpecialAttack(int specialAttack) {
        this.specialAttack = specialAttack;
    }

    public void specialMemberAttack(int specialMemberAttack) {
        this.specialMemberAttack = specialMemberAttack;
    }
}
