public class Guerrero implements Comparable<Guerrero> {

    private String nombre;
    private int fuerza;
    private Equipo equipo;

    public Guerrero(String nombre, int fuerza){ //para peleas individuales
        this.nombre = nombre;
        this.fuerza = fuerza;
        this.equipo = null;
    }

    public Guerrero(String nombre, int fuerza,Equipo equipo){ //para peleas en equipo
        this.nombre = nombre;
        this.fuerza = fuerza;
        this.equipo = equipo;
        this.equipo.agregarGuerrero(this);
    }

    public int getFuerza() {
        return fuerza;
    }

    public String getNombre() {
        return nombre;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    // Método compareTo para el Max-Heap (La fuerza mayor va primero)
    @Override
    public int compareTo(Guerrero otro) {
        return Integer.compare(otro.fuerza, this.fuerza); // en términos de ordenamiento. Usamos (otro.fuerza - this.fuerza)
    }

    @Override
    public String toString() {
        return nombre + " (" + fuerza + ")" + (equipo != null ? " [" + equipo.getNombre() + "]" : "");
    }

    public int combatir(Guerrero otro) {
        int resultadoComparacion = this.compareTo(otro);

        if (resultadoComparacion < 0) {
            int nuevaFuerza = this.getFuerza() - otro.getFuerza();
            this.setFuerza(nuevaFuerza);
            otro.setFuerza(0); // El perdedor muere
            return 1;

        } else if (resultadoComparacion > 0) {
            int nuevaFuerza = otro.getFuerza() - this.getFuerza();
            this.setFuerza(0); // El perdedor muere
            otro.setFuerza(nuevaFuerza);
            return -1;

        } else { // Ambos mueren
            this.setFuerza(0);
            otro.setFuerza(0);
            return 0;
        }
    }
}
