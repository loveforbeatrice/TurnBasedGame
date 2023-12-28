package BusinessLayer;

public class Villager extends Human{
    private final String job = "Villager";
    private final String generalType = "human";

    public Villager() {
        super();
    }
    @Override
    public String getJob() {
        return job;
    }
    @Override
    public String getGeneralType() {return generalType;}

}
