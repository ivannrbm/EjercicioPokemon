import java.util.*;

public class Entrenador {
    private String nombre;
    private List<Pokemon> equipo;
    private Set<Integer> usados;

    public Entrenador(String nombre, List<Pokemon> equipo) {
        this.nombre = nombre;
        this.equipo = equipo;
        this.usados = new HashSet<>();
    }

    public Pokemon elegirPokemon(int ronda) {
        return equipo.get(ronda); // simplificación: orden fijo
    }

    public String getNombre() { return nombre; }
}