import java.util.ArrayList;
import java.util.Scanner;

public class Vista {
    private Controller controller;
    private Scanner sc;

    public Vista() {
        this.sc = new Scanner(System.in);
        this.controller = new Controller(this); // pasa  vista a controller
    }

    public void mostrarMenu() {
        boolean running = true;
        while (running) {
            System.out.println("SIMULADOR DE PROCESOS - MENU");
            System.out.println("1) Crear proceso de CPU");
            System.out.println("2) Crear proceso de IO");
            System.out.println("3) Crear proceso daemon");
            System.out.println("4) Listar procesos");
            System.out.println("5) Ejecutar todos y registrar");
            System.out.println("0) Salir");
            System.out.print("Elige opción: ");

            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1":
                    System.out.print("Nombre: ");
                    String nameCpu = sc.nextLine();
                    Proceso pCpu = controller.crearCPU(nameCpu);
                    System.out.println("Creado: " + pCpu);
                    break;
                case "2":
                    System.out.print("Nombre: ");
                    String nameIo = sc.nextLine();
                    System.out.print("Dispositivo: ");
                    String dev = sc.nextLine();
                    Proceso pIo = controller.crearIO(nameIo, dev);
                    System.out.println("Creado: " + pIo);
                    break;
                case "3":
                    System.out.print("Nombre: ");
                    String nameDaem = sc.nextLine();
                    System.out.print("Persistente? (s/n): ");
                    String pr = sc.nextLine().trim().toLowerCase();
                    boolean persist = pr.startsWith("s");
                    Proceso pD = controller.crearDaemon(nameDaem, persist);
                    System.out.println("Creado: " + pD);
                    break;
                case "4":
                    ArrayList<Proceso> procs = controller.listarProcesos();
                    if (procs.isEmpty()) {
                        System.out.println("(cola vacía)");
                    } else {
                        System.out.println("Procesos en cola:");
                        for (Proceso p : procs) System.out.println(" - " + p);
                    }
                    break;
                case "5":
                    ArrayList<String> registros = controller.ejecutarTodosYRegistrar();
                    if (registros.isEmpty()) {
                        System.out.println("(no se ejecutó nada)");
                    } else {
                        System.out.println("Registros:");
                        for (String r : registros) System.out.println(r);
                    }
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        sc.close();
        System.out.println("Simulador finalizado.");
    }
}
