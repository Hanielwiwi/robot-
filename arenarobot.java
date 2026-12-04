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

public class arenarobot {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Robot> arena = new ArrayList<>();
        ArrayList<Robot> chatarra = new ArrayList<>();

        System.out.print("¿Cuantos robots van a participar? ");
        int cantidad = sc.nextInt();

        for (int i = 1; i <= cantidad; i++) {
            System.out.println("Robot " + i);
            sc.nextLine();
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Energia: ");
            int energia = sc.nextInt();
            System.out.print("Ataque: ");
            int ataque = sc.nextInt();
            arena.add(new Robot (nombre, energia, ataque));
        }
      int turno = 0;

      while (arena.size() > 1) {
        turno++;
        System.out.println("=== Turno " + turno + " ===");
        for (int i = 0; i < arena.size(); i++){
           System.out.print(i + ".");
           arena.get(i).mostrarEstado();
        }
        System.out.println("Turno de robot que juega: ");
        int jugador = sc.nextInt();

        while (jugador < 0 || jugador >= arena.size()) {
            System.out.println("Ese numero no existe. Numero del robot que juega: ");
            jugador = sc.nextInt();
            
        }
        System.out.println("1. Atacar");
        System.out.println("2. Reparar");
        System.out.println("3. opcion: ");
        int opcion = sc.nextInt();
       {
        if (opcion == 1) {
            System.out.println("numero del robot a atacar: ");
            int objetivo = sc.nextInt();

            while (objetivo < 0 || objetivo >= arena.size()) {
                System.out.println( "ese numero no existe. Numero del robot a atacar: ");
                objetivo = sc.nextInt();
            }

            if (objetivo == jugador) {
                System.out.println("un robot no puede atacarse a sí mismo" );
            } else {
                Robot atacado = arena.get(objetivo);
                    arena.get(jugador).atacar(atacado);

            }
            }
        }
        
      }  
    }
}
    
  
 
