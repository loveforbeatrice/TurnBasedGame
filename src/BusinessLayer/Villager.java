package BusinessLayer;

public class Villager extends Human{


    private final String job = "Villager";

    @Override
    public String getJob() {
        return job;
    }

    public Villager() {
        super();
    }

    //special override etmedim
}
