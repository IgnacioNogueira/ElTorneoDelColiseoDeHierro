import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class Equipo {
    private String nombre;
    List<Guerrero> guerreros;

    public Equipo(String nombre) {
        this.nombre = nombre;
        this.guerreros = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarGuerrero(Guerrero g) {
        this.guerreros.add(g);
    }

    public int getFuerzaEquipo(){
        if(guerreros.isEmpty()){
            return 0;
        }

        int fuerzaTotal = 0;
        for(Guerrero guerrero : this.guerreros){
            fuerzaTotal += guerrero.getFuerza();
        }
        return fuerzaTotal;
    }

    // OBLIGATORIO para el conteo con HashSet
    @Override
    public boolean equals(Object o) { //el compareTo define el orden entre dos objetos (A es mayor, menor o igual a B), por lo que es correcto usar equals que define la igualdad lógica entre dos objetos
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Equipo equipo = (Equipo) o;
        return nombre.equals(equipo.nombre); //en este caso lo comparo por nombre
    }

    // OBLIGATORIO para el conteo con HashSet. El HashSet fallará en reconocer equipos duplicados sin esto, llevando a un conteo incorrecto.
    @Override
    public int hashCode() {
        return nombre.hashCode();
    }
}
