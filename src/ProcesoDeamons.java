public class ProcesoDeamons extends Proceso{
    private final boolean persistent;

    public ProcesoDeamons(int pID, String name, boolean persistent) {
        super(pID, name);
        this.persistent = persistent;
    }

    @Override
    public String ejecutarse() {
        state = State.RUNNING;
        String mensaje = "Daemon[" + pID + "] ejecutó tarea en segundo plano";
        if (persistent) {
            state = State.READY; // sigue activo
            mensaje += " (sigue activo)";
        } else {
            state = State.TERMINATED; // termino
            mensaje += " (terminado)";
        }

        return mensaje;

    }
}
