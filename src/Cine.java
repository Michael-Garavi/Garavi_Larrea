import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Cine {
    private Peliculas pelis;
    private int precio = 5;
    private int capacidad = 17;

    // capacidades por película
    private int capPiratas = capacidad;
    private int capNaruto  = capacidad;
    private int capAntman  = capacidad;

    // "colas" de compras con ArrayList
    private ArrayList<Compras> colaPiratas = new ArrayList<Compras>();
    private ArrayList<Compras> colaNaruto  = new ArrayList<Compras>();
    private ArrayList<Compras> colaAntman  = new ArrayList<Compras>();

    // pila historial para deshacer
    private Stack<Compras> historial = new Stack<Compras>();

    // lista de cédulas usadas
    private ArrayList<String> cedulas = new ArrayList<String>();

    public Cine(Peliculas pelis) {
        this.pelis = pelis;
    }

    public Compras comprar(String pelicula, String cedula, int cantidad) {
        if (cedula == null || cedula.trim().isEmpty()) {
            throw new IllegalArgumentException("Cédula vacía.");
        }
        if (cedulas.contains(cedula)) {
            throw new IllegalArgumentException("La cédula ya fue usada.");
        }
        if (cantidad < 1 || cantidad > 5) {
            throw new IllegalArgumentException("Solo se puede entre 1 y 5 entradas.");
        }

        Compras compra = new Compras(pelicula, cedula, cantidad);

        if (pelicula.equals(pelis.getPIRATAS())) {
            if (cantidad > capPiratas) throw new IllegalArgumentException("No hay suficientes asientos en PIRATAS.");
            colaPiratas.add(compra);
            capPiratas -= cantidad;
        } else if (pelicula.equals(pelis.getNARUTO())) {
            if (cantidad > capNaruto) throw new IllegalArgumentException("No hay suficientes asientos en NARUTO.");
            colaNaruto.add(compra);
            capNaruto -= cantidad;
        } else if (pelicula.equals(pelis.getANTMAN())) {
            if (cantidad > capAntman) throw new IllegalArgumentException("No hay suficientes asientos en ANTMAN.");
            colaAntman.add(compra);
            capAntman -= cantidad;
        } else {
            throw new IllegalArgumentException("Película inválida.");
        }

        historial.push(compra);
        cedulas.add(cedula);

        return compra;
    }

    public Compras deshacerUltima() {
        if (historial.isEmpty()) return null;

        Compras ultima = historial.pop();
        if (ultima.getPelicula().equals(pelis.getPIRATAS())) {
            colaPiratas.remove(ultima);
            capPiratas += ultima.getCantidad();
        } else if (ultima.getPelicula().equals(pelis.getNARUTO())) {
            colaNaruto.remove(ultima);
            capNaruto += ultima.getCantidad();
        } else if (ultima.getPelicula().equals(pelis.getANTMAN())) {
            colaAntman.remove(ultima);
            capAntman += ultima.getCantidad();
        }
        cedulas.remove(ultima.getCedula());

        return ultima;
    }

    public int ingresosPiratas() {
        int total = 0;
        for (Compras c : colaPiratas) total += c.getCantidad() * precio;
        return total;
    }

    public int ingresosNaruto() {
        int total = 0;
        for (Compras c : colaNaruto) total += c.getCantidad() * precio;
        return total;
    }

    public int ingresosAntman() {
        int total = 0;
        for (Compras c : colaAntman) total += c.getCantidad() * precio;
        return total;
    }

    public int disponiblesPiratas() { return capPiratas; }
    public int disponiblesNaruto()  { return capNaruto; }
    public int disponiblesAntman()  { return capAntman; }

    public List<Compras> todasLasCompras() {
        ArrayList<Compras> todas = new ArrayList<Compras>();
        todas.addAll(colaPiratas);
        todas.addAll(colaNaruto);
        todas.addAll(colaAntman);
        return todas;
    }

    public Peliculas getPelis() {
        return pelis;
    }

    public int getPrecio() {
        return precio;
    }
}

