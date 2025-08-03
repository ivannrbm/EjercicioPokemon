public class HabilidadEspecial {
     private String nombre;
    private String efecto; 
    private int valorEfecto;
    private int probabilidadActivacion;

    public HabilidadEspecial(String nombre, String efecto, int valorEfecto, int probabilidadActivacion) {
        this.nombre = nombre;
        this.efecto = efecto;
        this.valorEfecto = valorEfecto;
        this.probabilidadActivacion = probabilidadActivacion;
    }

    public boolean seActiva() {
        return (int)(Math.random() * 100) < probabilidadActivacion;
    }

    public String getEfecto() { return efecto; }
    public int getValorEfecto() { return valorEfecto; }
    public String getNombre() { return nombre; }
}