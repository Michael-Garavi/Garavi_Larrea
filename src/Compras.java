public class Compras {
    private String pelicula;
    private String cedula;
    private int cantidad;

    public Compras(String pelicula, String cedula, int cantidad) {
        this.pelicula = pelicula;
        this.cedula = cedula;
        this.cantidad = cantidad;
    }

    public String getPelicula() {
        return pelicula;
    }

    public void setPelicula(String pelicula) {
        this.pelicula = pelicula;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "Compras{" +
                "pelicula='" + pelicula +
        ", cedula='" + cedula +
        ", cantidad=" + cantidad;
    }
}