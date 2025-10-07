import java.util.Random;

public class ProcesoIO extends Proceso{

    private String device;
    private Random rnd = new Random();

    public ProcesoIO(int pID, String name, String device) {
        super(pID, name);
        this.device = (device == null || device.isEmpty()) ? "device" : device;
    }

    @Override
    public String ejecutarse() {
        state = State.RUNNING;
        state = State.BLOCKED;
        int tEspera = rnd.nextInt(5) + 1;
        // para simular el tiempo de espera de cuando conectamos algo
        state = State.TERMINATED;
        return "IO Proces[" + pID + "] accecio a " + device + "(latencia = " + tEspera + ") termino";

    }
}
