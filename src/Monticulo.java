import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Monticulo {

    private final List<Guerrero> guerreros;

    public Monticulo() {
        this.guerreros = new ArrayList<>();
        this.guerreros.add(null);  // El índice 0 se deja vacío.
    }

    public int getCantidadGuerreros() {
        return this.guerreros.size() - 1; //el -1 para evitar el nulo
    }

    // Métodos de Navegación

    private int getPadre(int i) { return i / 2; }
    private int getHijoIzquierdo(int i) { return 2 * i; }
    private int getHijoDerecho(int i) { return 2 * i + 1; }
    private int getUltimoIndice() { return this.guerreros.size() - 1; }
    public Guerrero getNodoRaiz() {
        if (monticuloVacio()) {
            throw new NoSuchElementException("Montículo vacío.");
        }

        return this.guerreros.get(1); // El guerrero más fuerte está en la raíz
    }

    public int getTamanoReal() {
        return getUltimoIndice(); // Expone el valor sin exponer el método privado
    }

    public Guerrero getGuerreroEnIndice(int i) {
        if (i < 1 || i > getUltimoIndice()) {
            throw new IndexOutOfBoundsException("Índice fuera del rango del montículo.");
        }
        return this.guerreros.get(i);
    }

    // Validación en Montículos

    public boolean monticuloVacio() {return this.guerreros.size() <= 1;}

    private int compararGuerrero(int i, int j) {
        Guerrero g1 = this.guerreros.get(i);
        Guerrero g2 = this.guerreros.get(j);

        return g1.compareTo(g2);
    }

    // Intercambios

    public void insertarNodo(Guerrero g) {
        this.guerreros.add(g);
        intercambiarHaciaArriba(getUltimoIndice());
    }

    private void intercambio(int i, int j) {
        Guerrero temp = this.guerreros.get(i);
        this.guerreros.set(i, this.guerreros.get(j));
        this.guerreros.set(j, temp);
    }

    public Guerrero removerGuerrero(){ //esto se puede utilizar por si se muere el más fuerte. Debemos hacer intercambios y hacer eliminaciones desde la raíz
        if(this.monticuloVacio()){
            throw new NoSuchElementException("Montículo vacío.");
        }

        Guerrero maxGuerrero = getNodoRaiz();

        if (this.guerreros.size() > 2) { //si el monticulo tiene más de dos elementos, tiene que eliminar uno de los dos
            this.guerreros.set(1, this.guerreros.remove(getUltimoIndice()));
            intercambiarHaciaAbajo(1); // Intercambiar hacia abajo para restablecer la propiedad del montículo

        } else {
            this.guerreros.remove(1); // Eliminar la raíz
        }
        return maxGuerrero;
    }

    private void intercambiarHaciaArriba(int i) {
        while (i > 1) { //mientras no esté en la cima
            int padre = getPadre(i);
            // Si el hijo (i) tiene mayor fuerza (es 'mayor') que el padre

            if (compararGuerrero(i, padre) < 0) {
                intercambio(i, padre);
                i = padre;
            } else {
                break;
            }
        }
    }

    private void intercambiarHaciaAbajo(int i) {
        int ultIndice = getUltimoIndice();

        while (getHijoIzquierdo(i) <= ultIndice) {
            int izquierdo = getHijoIzquierdo(i);
            int derecho = getHijoDerecho(i);
            int guerreroMasFuerte = izquierdo;

            // Determinar si el hijo derecho tiene MAYOR fuerza que el izquierdo
            if (derecho <= ultIndice && compararGuerrero(derecho, izquierdo) < 0) {
                guerreroMasFuerte = derecho;
            }

            // Si el elemento actual (padre) tiene MENOR fuerza que su hijo más fuerte
            if (compararGuerrero(i, guerreroMasFuerte) > 0) {
                intercambio(i, guerreroMasFuerte);
                i = guerreroMasFuerte;
            } else {
                break;
            }
        }
    }



}
