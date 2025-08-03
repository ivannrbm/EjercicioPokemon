import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Pokemon> pokes1 = Arrays.asList(
            new Pokemon("Charmander", "Fuego", 50, 40, new HabilidadEspecial("Llama Final", "ataque", 15, 30)),
            new Pokemon("Bulbasaur", "Planta", 45, 50, new HabilidadEspecial("Escudo Natural", "defensa", 20, 20)),
            new Pokemon("Squirtle", "Agua", 40, 60, new HabilidadEspecial("Impacto Relámpago", "dañoEnemigo", 10, 25)),
            new Pokemon("Pikachu", "Eléctrico", 55, 30, new HabilidadEspecial("Rayo", "ataque", 20, 35))
        );

        List<Pokemon> pokes2 = Arrays.asList(
            new Pokemon("Vulpix", "Fuego", 48, 38, new HabilidadEspecial("Llama Final", "ataque", 15, 30)),
            new Pokemon("Chikorita", "Planta", 43, 52, new HabilidadEspecial("Escudo Natural", "defensa", 20, 20)),
            new Pokemon("Psyduck", "Agua", 42, 58, new HabilidadEspecial("Impacto Relámpago", "dañoEnemigo", 10, 25)),
            new Pokemon("Magnemite", "Eléctrico", 50, 35, new HabilidadEspecial("Rayo", "ataque", 20, 35))
        );

        Entrenador ash = new Entrenador("Ash", pokes1);
        Entrenador misty = new Entrenador("Misty", pokes2);

        Batalla batalla = new Batalla(ash, misty);
        batalla.iniciar();
    }
}