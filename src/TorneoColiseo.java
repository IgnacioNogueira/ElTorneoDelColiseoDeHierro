import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TorneoColiseo {

    private final Monticulo monticuloGuerreros;

    public TorneoColiseo(List<Guerrero> guerreros) {
        this.monticuloGuerreros = new Monticulo();
        for (Guerrero g : guerreros) {
            this.monticuloGuerreros.insertarNodo(g);
        }
    }

    public void torneoSinEquipos(){

        System.out.println("\n--- Inicio del Torneo Individual en el Coliseo de Hierro ---");

        // Continuar mientras haya al menos dos guerreros para un combate.
        while (monticuloGuerreros.getCantidadGuerreros() >= 2) { //Mientras haya concursantes por pelear

            // 1. Extraer a los dos guerreros más fuertes del Montículo (O(log n) cada uno).
            Guerrero g1 = monticuloGuerreros.removerGuerrero(); // Más fuerte
            Guerrero g2 = monticuloGuerreros.removerGuerrero(); // Segundo más fuerte

            System.out.println("\nCombate: " + g1.getNombre() + " (" + g1.getFuerza() + ") vs " + g2.getNombre() + " (" + g2.getFuerza() + ")");

            // 2. Ejecutar la batalla y gestionar la reinserción del ganador (si aplica).
            int resultado = combateEntreGuerreros(g1, g2);
            mostrarResultadoCombate(resultado,g1,g2,1);
        }

        mostrarResultadoCombateIndividual();

    }

    public int getCantidadEquiposVivos() {
        Set<Equipo> equiposVivos = new HashSet<>();
        int ultimoIndice = monticuloGuerreros.getTamanoReal();

        // Iteramos sobre todos los guerreros DENTRO del Montículo
        for (int i = 1; i <= ultimoIndice; i++) {
            Guerrero g = monticuloGuerreros.getGuerreroEnIndice(i);
            equiposVivos.add(g.getEquipo());
        }

        return equiposVivos.size();
    }

    private Guerrero encontrarSiguienteOponenteMasFuerte(Guerrero g1) {

        // Lista temporal para almacenar a los guerreros saltados (teammates).
        List<Guerrero> guerrerosSaltados = new ArrayList<>();
        Guerrero oponente = null;

        // Bucle de búsqueda: Continúa mientras haya guerreros en el montículo.
        while (!monticuloGuerreros.monticuloVacio()) {
            // Extraer al siguiente más fuerte del Montículo
            Guerrero temp = monticuloGuerreros.removerGuerrero();

            // Verificación de la condición del equipo (usando getEquipo().equals() y getNombre()):
            if (!temp.getEquipo().getNombre().equals(g1.getEquipo().getNombre())) {

                // ¡Oponente encontrado! (g2)
                oponente = temp;
                return oponente;

            } else {
                // El guerrero es un compañero de equipo (saltado).
                guerrerosSaltados.add(temp);
            }
        }
        // REINSERCIÓN OBLIGATORIA: Devolver todos los guerreros saltados al Montículo.
        for (Guerrero g : guerrerosSaltados) {
            monticuloGuerreros.insertarNodo(g);
        }

        return oponente; // no se encuentra el oponente, devuelve null
    }

    public void torneoPorEquipos(){

        System.out.println("\n--- Inicio del Torneo por equipos en el Coliseo de Hierro ---");

        while (getCantidadEquiposVivos() >= 2) {

            // 1. Extraer al más fuerte (la raíz)
            Guerrero g1 = monticuloGuerreros.removerGuerrero();

            // 2. Buscar al oponente válido (maneja la reinserción de los saltados internamente)
            Guerrero g2 = encontrarSiguienteOponenteMasFuerte(g1);

            if (g2 != null) {

                // Caso A: Oponente encontrado. Procede el combate.

                System.out.println("\n---------------------------------------------------");
                System.out.println("⚔️ INICIO DE COMBATE ⚔️");
                System.out.println("---------------------------------------------------");

                // Guerrero 1
                System.out.println("Guerrero 1: "
                        + g1.getNombre() + " (" + g1.getFuerza() + ")"
                        + " - Equipo: " + g1.getEquipo().getNombre());

                System.out.println("                    VS");

                // Guerrero 2
                System.out.println("Guerrero 2: "
                        + g2.getNombre() + " (" + g2.getFuerza() + ")"
                        + " - Equipo: " + g2.getEquipo().getNombre());
                System.out.println("---------------------------------------------------");


                // Ejecutar la batalla y gestionar la reinserción del ganador.
                int resultado = combateEntreGuerreros(g1, g2);
                mostrarResultadoCombate(resultado,g1,g2,2);

            } else {
                // Caso B: No hay oponente válido (g2 == null).
                // Esto significa que todos los guerreros restantes son compañeros de g1.

                // Reinsertar a g1 para que el Montículo no pierda al líder de su equipo.
                monticuloGuerreros.insertarNodo(g1);

                System.out.println("\n--- Condición de Finalización ---\n" +
                        "El Equipo " + g1.getEquipo().getNombre() +
                        " es el único que queda con combatientes activos. El torneo finaliza.");
            }
        }

        mostrarResultadoCombatePorEquipos();
    }


    public int combateEntreGuerreros(Guerrero g1, Guerrero g2) {

        // El método batallar modifica las fuerzas de g1 y g2 in situ.
        int resultadoCombate = g1.combatir(g2);

        // El Montículo se gestiona solo con inserciones, ya que ambos guerreros
        // fueron extraídos (removidos) antes de llamar a esta función.

        if (resultadoCombate == 1) {
            // Solo reinsertamos al ganador.
            monticuloGuerreros.insertarNodo(g1);

        } else if (resultadoCombate == -1) {
            // Caso 2: Gana g2 (fuerza > 0). g1 (fuerza 0) está muerto.
            // Solo reinsertamos al ganador.
            monticuloGuerreros.insertarNodo(g2);

        } else {
            // Caso 3: Empate (Doble KO). Ambos tienen fuerza 0.
            System.out.println("¡Doble KO! Ambos guerreros empatan en fuerza");
        }

        return resultadoCombate;
    }

    // Impresiones:

    public static void mostrarResultadoCombate(int resultadoCombate, Guerrero g1, Guerrero g2, int tipoCombate) {

        // Preparamos las cadenas de información del equipo de forma condicional
        // Si tipoCombate es 2, se añade el nombre del equipo entre paréntesis.
        String equipoInfoG1 = (tipoCombate == 2) ? " (" + g1.getEquipo().getNombre() + ")" : "";
        String equipoInfoG2 = (tipoCombate == 2) ? " (" + g2.getEquipo().getNombre() + ")" : "";

        // Construimos los nombres completos para la salida, incluyendo el equipo si es necesario.
        String nombreCompletoG1 = g1.getNombre() + equipoInfoG1;
        String nombreCompletoG2 = g2.getNombre() + equipoInfoG2;

        System.out.println("\n--- Resultado del Combate ---");

        switch (resultadoCombate) {
            case 1:
                // Gana g1 (el que llamó al método)
                System.out.println("¡Victoria aplastante!");
                System.out.println(nombreCompletoG1 + " vence a " + nombreCompletoG2 + ".");
                System.out.println(nombreCompletoG1 + " sobrevive con fuerza: " + g1.getFuerza());
                break;
            case -1:
                // Gana g2 (el oponente)
                System.out.println("¡El oponente ha sido superior!");
                System.out.println(nombreCompletoG2 + " vence a " + nombreCompletoG1 + ".");
                System.out.println(nombreCompletoG2 + " sobrevive con fuerza: " + g2.getFuerza());
                break;
            case 0:
                // Empate
                System.out.println(nombreCompletoG1 + " y " + nombreCompletoG2 + ", han muerto.");
                break;
            default:
                System.out.println("Error: Resultado de combate no reconocido.");
        }
    }

    private void mostrarResultadoCombateIndividual(){
        System.out.println("\n--- RESULTADO FINAL DEL TORNEO INDIVIDUAL 1V1 ---");
        if (monticuloGuerreros.getCantidadGuerreros() == 1) {
            Guerrero campeon = monticuloGuerreros.getNodoRaiz();
            System.out.println("¡El GUERRERO CAMPEÓN es: " + campeon.getNombre() + "!");
            System.out.println("Fuerza final: " + campeon.getFuerza());
        } else {
            System.out.println("La arena queda sembrada de cadáveres. No hay Campeón.");
        }
    }

    private void mostrarResultadoCombatePorEquipos(){
        System.out.println("\n--- RESULTADO FINAL DEL TORNEO POR EQUIPOS ---");

        if (monticuloGuerreros.getCantidadGuerreros() == 1) {
            Guerrero campeon = monticuloGuerreros.getNodoRaiz(); //con tal de obtener el capitan (el más fuerte, te puede decir el equipo y ya con eso es suficiente)
            System.out.println("¡El equipo ganador es: " + campeon.getEquipo().getNombre() + "!");
            System.out.println("Fuerza final del equipo: " + campeon.getEquipo().getFuerzaEquipo());
        } else {
            System.out.println("La arena queda sembrada de cadáveres. No hay equipo Campeón.");
        }

    }
}
