import java.util.ArrayList;

public class Controller {
    private ArrayList<Proceso> procesos;
    private static int nextPID = 1;
    private Vista vista;
    private boolean run;

    public Controller(Vista vista) {
        this.procesos = new ArrayList<Proceso>();
        this.vista = vista;
        this.run = true;
    }

    private static int reservarPID() {
        return nextPID++;
    }

    //creamos los procesos de cpu
    public Proceso crearCPU(String name) {
        int pid = reservarPID();
        Proceso nuevo = new ProcesoCPU(pid, name);
        procesos.add(nuevo);
        return nuevo;

    }
    //creamos los procesos de IO
    public Proceso crearIO(String name, String device) {
        int pid = reservarPID();
        Proceso nuevo = new ProcesoIO(pid, name, device);
        procesos.add(nuevo);
        return nuevo;
    }


    //creamos los procesos de Daemons
    public Proceso crearDaemon(String name, boolean persistent) {
        int pid = reservarPID();
        Proceso nuevo = new ProcesoDeamons(pid, name, persistent);
        procesos.add(nuevo);
        return nuevo;
    }


    // hacemos una copiacopia
    public ArrayList<Proceso> listarProcesos() {
        return new ArrayList<Proceso>(procesos);
    }

    public ArrayList<String> ejecutarTodosYRegistrar() {
        ArrayList<String> registros = new ArrayList<String>();
        ArrayList<Proceso> toRemove = new ArrayList<Proceso>();

        // Iteramos sobre la copia para evitar error
        ArrayList<Proceso> snapshot = new ArrayList<Proceso>(procesos);
        for (Proceso p : snapshot) {
            String registro = p.ejecutarse();
            registros.add(registro);
            if (p.getState() == Proceso.State.TERMINATED) {
                toRemove.add(p);
            }
        }

        // eliminar los procesos terminados
        for (Proceso t : toRemove) {
            procesos.remove(t);
        }
        return registros;
    }
}
