package BusinessLayer;
public abstract class Member{
    public String generalType;

    public String getGeneralType() {
        return generalType;
    }

    public abstract int RandomPointsAssignment();
    public abstract int RandomSpeedAssignment();
    public abstract int RandomAttackAssignment();




}
