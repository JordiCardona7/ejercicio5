public class ProcesoCPU extends Proceso{
    public ProcesoCPU(int pID, String name) {
        super(pID, name);
    }

    @Override
    public String ejecutarse() {
        state = State.RUNNING;

        long acc = 0;
        for (int i = 0; i < 10000; i++) {
            acc += (i * 31) % 97;
        }
        state = State.TERMINATED;
        return "ProcesoCPU[" + pID + "] completado. Resultado=" + acc;

    }
}
