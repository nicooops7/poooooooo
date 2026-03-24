import java.util.ArrayList;
import java.util.Scanner;

public class DemoPabellonCirugia {

    private ArrayList<PabellonCirugia> pabellones;

    public DemoPabellonCirugia() {
        pabellones = new ArrayList<>();
    }

    public static void main(String[] args) {
        DemoPabellonCirugia demo = new DemoPabellonCirugia();
        demo.procesa();
    }

    public void procesa() {
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 6; i++) {
            int numero = 0;
            boolean numeroValido = false;

            while (!numeroValido) {
                System.out.print("Ingrese numero de pabellon " + (i + 1) + ": ");
                if (scanner.hasNextInt()) {
                    numero = scanner.nextInt();
                    if (numero > 0) {
                        numeroValido = true;
                    } else {
                        System.out.println("El numero debe ser mayor a 0.");
                    }
                } else {
                    System.out.println("Ingrese un numero valido.");
                    scanner.next();
                }
            }
            scanner.nextLine();

            String especialidad = "";
            boolean especialidadValida = false;

            while (!especialidadValida) {
                System.out.print("Ingrese especialidad de pabellon " + (i + 1) + ": ");
                especialidad = scanner.nextLine();
                if (!especialidad.trim().isEmpty()) {
                    especialidadValida = true;
                } else {
                    System.out.println("La especialidad no puede estar vacia.");
                }
            }

            PabellonCirugia pabellon = new PabellonCirugia(numero, especialidad);
            pabellones.add(pabellon);
        }

        for (int i = 0; i < pabellones.size(); i++) {
            if (i % 2 == 0) {
                pabellones.get(i).setEstado(Estado.OCUPADO);
            }
        }

        System.out.println("Datos de todos los pabellones:");
        for (PabellonCirugia pabellon : pabellones) {
            System.out.println(pabellon.toString());
        }

        System.out.println("Pabellones iguales y sus posiciones:");
        boolean hayIguales = false;

        for (int i = 0; i < pabellones.size(); i++) {
            for (int j = i + 1; j < pabellones.size(); j++) {
                if (pabellones.get(i).equals(pabellones.get(j))) {
                    System.out.println("Posicion " + i + " y posicion " + j + " son iguales.");
                    hayIguales = true;
                }
            }
        }

        if (!hayIguales) {
            System.out.println("No hay pabellones iguales.");
        }

        scanner.close();
    }
}