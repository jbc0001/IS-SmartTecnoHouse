public class Sensor {

    private final String id;
    private final String nombre;
    private final String tipo;
    private final String ubicacion;

    public Sensor(String id, String nombre, String tipo, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.ubicacion = ubicacion;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    @Override
    public String toString() {
        return "Sensor: " + id
                + " | Nombre: " + nombre
                + " | Tipo: " + tipo
                + " | Ubicación: " + ubicacion;
    }
}
