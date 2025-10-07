public abstract class Proceso {
    protected int pID;
    protected String name;
    protected State state;

    enum State{
        READY, RUNNING, BLOCKED, TERMINATED
    }

    public Proceso(int pID, String name){
        this.pID = pID;
        this.name = name;
        this.state = State.READY;


    }

    public int getpID() {
        return pID;
    }

    public String getName() {
        return name;
    }

    public State getState() {
        return state;
    }

    public abstract String ejecutarse();

    @Override
    public String toString() {
        return "Proceso{" +
                "pID=" + pID +
                ", name='" + name + '\'' +
                ", state=" + state +
                '}';
    }
}
