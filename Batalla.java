public class Batalla {
    private Entrenador e1, e2;

    public Batalla(Entrenador e1, Entrenador e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    public void iniciar() {
        int victoriasE1 = 0, victoriasE2 = 0;

        for (int ronda = 0; ronda < 4; ronda++) {
            System.out.println("\n--- RONDA " + (ronda+1) + " ---");
            Pokemon p1 = e1.elegirPokemon(ronda);
            Pokemon p2 = e2.elegirPokemon(ronda);

            p1.activarHabilidad();
            p2.activarHabilidad();

            int poder1 = p1.calcularPoder(p2.getTipo());
            int poder2 = p2.calcularPoder(p1.getTipo());

            System.out.println(e1.getNombre() + " usa a " + p1.getNombre() + " con poder " + poder1);
            System.out.println(e2.getNombre() + " usa a " + p2.getNombre() + " con poder " + poder2);

            if (poder1 > poder2) {
                System.out.println("Ganador: " + e1.getNombre());
                victoriasE1++;
            } else if (poder2 > poder1) {
                System.out.println("Ganador: " + e2.getNombre());
                victoriasE2++;
            } else {
                System.out.println("Empate");
            }

            p1.resetearHabilidad();
            p2.resetearHabilidad();
        }

        System.out.println("\n--- RESULTADO FINAL ---");
        if (victoriasE1 > victoriasE2) {
            System.out.println("GANADOR FINAL: " + e1.getNombre());
        } else if (victoriasE2 > victoriasE1) {
            System.out.println("GANADOR FINAL: " + e2.getNombre());
        } else {
            System.out.println("EMPATE GENERAL");
        }
    }
}