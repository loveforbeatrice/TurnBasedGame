package BusinessLayer;
public abstract class Member{
    public String type;

    public String getType() {
        return type;
    }

    public abstract int RandomPointsAssignment();
    public abstract int RandomSpeedAssignment();
    public abstract int RandomAttackAssignment();




}
