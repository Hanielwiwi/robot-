import java.util.ArrayList;
import java.util.Scanner;

class Robot {
    String nombre;
    Integer energia;
    Integer ataque;
    Integer reparaciones;

    Robot(String nombre, Integer energia, Integer ataque) {
        this.nombre = nombre;
        this.energia = energia;
        this.ataque = ataque;
        this.reparaciones = 2;
    }

    void atacar(Robot otro) {
        otro.energia = otro.energia - this.ataque;
        System.out.println(this.nombre + " ataco a " + otro.nombre + ", le hizo " + this.ataque
                + " de daño y lo dejo con " + otro.energia + " de energia");
    }

    void reparar() {
        if (reparaciones > 0) {
            energia = energia + 20;
            reparaciones = reparaciones - 1;
            System.out.println(nombre + " se reparo: +20 de energia. Ahora tiene " + energia
                    + " (le quedan " + reparaciones + " reparaciones)");
        } else {
            System.out.println(nombre + " ya no tiene reparaciones disponibles");
        }
    }

    void mostrarEstado() {
        System.out.println(nombre + " | Energia: " + energia + " | Ataque: " + ataque
                + " | Reparaciones: " + reparaciones);
    }

    boolean estaActivo() {
        return energia > 0;
    }
}

public class robots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Robot> arena = new ArrayList<Robot>();
        ArrayList<Robot> chatarra = new ArrayList<Robot>(); 

        System.out.print("¿Cuantos robots van a participar? ");
        int cantidad = sc.nextInt();

        for (int i = 1; i <= cantidad; i++) {
            System.out.println("Robot " + i);
            sc.nextLine(); 
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Energia: ");
            Integer energia = sc.nextInt();
            System.out.print("Ataque: ");
            Integer ataque = sc.nextInt();

            arena.add(new Robot(nombre, energia, ataque));
        }

        int turno = 0;

        while (arena.size() > 1) {
            turno++;
            System.out.println("===== Turno " + turno + " =====");

            for (int i = 0; i < arena.size(); i++) {
                System.out.print(i + ". ");
                arena.get(i).mostrarEstado();
            }

            System.out.print("Numero del robot que juega: ");
            int jugador = sc.nextInt();

            while (jugador < 0 || jugador >= arena.size()) {
                System.out.print("Ese numero no existe. Numero del robot que juega: ");
                jugador = sc.nextInt();
            }

            System.out.println("1. Atacar");
            System.out.println("2. Reparar");
            System.out.print("Opcion: ");
            int opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.print("Numero del robot a atacar: ");
                int objetivo = sc.nextInt();


                while (objetivo < 0 || objetivo >= arena.size()) {
                    System.out.print("Ese numero no existe. Numero del robot a atacar: ");
                    objetivo = sc.nextInt();
                }


                if (jugador == objetivo) {
                    System.out.println("Un robot no puede atacarse a si mismo");
                } else {
                    Robot atacado = arena.get(objetivo);
                    arena.get(jugador).atacar(atacado);

                    if (!atacado.estaActivo()) {
                        System.out.println(atacado.nombre + " quedo fuera de combate");
                        arena.remove(atacado);
                        chatarra.add(atacado);
                    }
                }
            } else if (opcion == 2) {
                arena.get(jugador).reparar();
            }
        }

        System.out.println("Ganador: " + arena.get(0).nombre);

        System.out.println("Robots eliminados en orden:");
        for (Robot robot : chatarra) {
            System.out.println(robot.nombre);
        }
        System.out.println("El torneo duro " + turno + " turnos");
    }
}