package BusinessLayer;

public class Villager extends Human{


    private final String job = "Villager";
    private final String generalType = "human";

    @Override
    public String getJob() {
        return job;
    }

    public Villager() {
        super();
    }

    //special override etmedim

    @Override
    public String getGeneralType() {
        return generalType;
    }
}
