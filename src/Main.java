import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // --- Simulación 1 - No equipos: Gana Darius
        List<Guerrero> guerrerosSinEquipo = new ArrayList<>();
        guerrerosSinEquipo.add(new Guerrero("Ragnar", 7));
        guerrerosSinEquipo.add(new Guerrero("Kael", 4));
        guerrerosSinEquipo.add(new Guerrero("Darius", 9));
        //guerrerosSinEquipo.add(new Guerrero("Darius2", 9)); // Descomentar esto para empate y que mueran todos
        guerrerosSinEquipo.add(new Guerrero("Ordan", 3));

        TorneoColiseo torneo1 = new TorneoColiseo(guerrerosSinEquipo);
        torneo1.torneoSinEquipos();

        // --- Simulación 2 - Equipos:

        Equipo azul = new Equipo("Azul");
        Equipo rojo = new Equipo("Rojo");
        Equipo verde = new Equipo("Verde");
        Equipo amarillo = new Equipo("Amarillo");

        List<Guerrero> equipoDeGuerreros = new ArrayList<>();

        // AZUL - DISEÑADO PARA GANAR
        equipoDeGuerreros.add(new Guerrero("Kaelen, el Ascendido", 1000, azul));
        equipoDeGuerreros.add(new Guerrero("Lyra, la Tempestad", 15, azul));
        equipoDeGuerreros.add(new Guerrero("Zylos, el Vigilante", 8, azul));

        // ROJO
        equipoDeGuerreros.add(new Guerrero("Rathos, el Cruel", 14, rojo));
        equipoDeGuerreros.add(new Guerrero("Vex, el Invasor", 10, rojo));
        equipoDeGuerreros.add(new Guerrero("Grim, el Purgador", 5, rojo));
        equipoDeGuerreros.add(new Guerrero("Nox, la Niebla", 4, rojo));

        // VERDE - UN SOLO MIEMBRO
        equipoDeGuerreros.add(new Guerrero("Orion, el Monarca", 15, verde));

        // AMARILLO
        equipoDeGuerreros.add(new Guerrero("Drakon, la Sombra", 12, amarillo));
        equipoDeGuerreros.add(new Guerrero("Elara, la Llama", 10, amarillo));

        TorneoColiseo torneo2 = new TorneoColiseo(equipoDeGuerreros);

        // Asumiendo que este es tu método para el torneo por equipos
        torneo2.torneoPorEquipos();

    }
}