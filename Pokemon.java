public class Pokemon {
    private String nombre;
    private String tipo;
    private int ataque;
    private int defensa;
    private HabilidadEspecial habilidad;
    private boolean habilidadActiva;

    public Pokemon(String nombre, String tipo, int ataque, int defensa, HabilidadEspecial habilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.habilidad = habilidad;
        this.habilidadActiva = false;
    }

    public int calcularPoder(String tipoEnemigo) {
        int poder = ataque;
        poder += calcularBonusTipo(tipoEnemigo);
        if (habilidadActiva && (habilidad.getEfecto().equals("ataque"))) {
            poder += habilidad.getValorEfecto();
        }
        return poder;
    }

    public int calcularBonusTipo(String tipoEnemigo) {
        if ((tipo.equals("Fuego") && tipoEnemigo.equals("Planta")) ||
            (tipo.equals("Planta") && tipoEnemigo.equals("Agua")) ||
            (tipo.equals("Agua") && tipoEnemigo.equals("Fuego")) ||
            (tipo.equals("Eléctrico") && tipoEnemigo.equals("Agua"))) {
            return 20;
        } else if ((tipo.equals("Fuego") && tipoEnemigo.equals("Agua")) ||
                   (tipo.equals("Planta") && tipoEnemigo.equals("Fuego")) ||
                   (tipo.equals("Agua") && tipoEnemigo.equals("Planta"))) {
            return -10;
        } else {
            return 0;
        }
    }

    public void activarHabilidad() {
        if (habilidad.seActiva()) {
            habilidadActiva = true;
        }
    }

    public void resetearHabilidad() {
        habilidadActiva = false;
    }

    public String getTipo() { return tipo; }
    public HabilidadEspecial getHabilidad() { return habilidad; }
    public String getNombre() { return nombre; }
}
