public class Sensor {

    private final String id;
    private final String nombre;
    private final String tipo;
    private final String ubicacion;
    private Double valor;

    public Sensor(String id, String nombre, String tipo, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.valor = null;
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

    public Double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Sensor: " + id
                + " | Nombre: " + nombre
                + " | Tipo: " + tipo
                + " | Ubicación: " + ubicacion
                + " | Valor: " + (valor == null ? "Sin lectura" : valor);
    }
}
