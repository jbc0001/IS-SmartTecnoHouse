import java.util.ArrayList;
import java.util.List;

public class GestorSensores {

    private final List<Sensor> sensores = new ArrayList<>();

    public boolean registrarSensor(Sensor sensor) {

        if (sensor == null
                || campoVacio(sensor.getId())
                || campoVacio(sensor.getNombre())
                || campoVacio(sensor.getTipo())
                || campoVacio(sensor.getUbicacion())) {
            return false;
        }

        if (buscarSensor(sensor.getId()) != null) {
            return false;
        }

        sensores.add(sensor);
        return true;
    }

    public Sensor buscarSensor(String id) {

        for (Sensor sensor : sensores) {
            if (sensor.getId().equals(id)) {
                return sensor;
            }
        }

        return null;
    }

    public List<Sensor> listarSensores() {
        return new ArrayList<>(sensores);
    }

    public boolean actualizarValor(String id, String valor) {

        Sensor sensor = buscarSensor(id);

        if (sensor == null || campoVacio(valor)) {
            return false;
        }

        try {
            double valorNumerico = Double.parseDouble(valor);

            if (!Double.isFinite(valorNumerico)) {
                return false;
            }

            sensor.setValor(valorNumerico);
            return true;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean campoVacio(String campo) {
        return campo == null || campo.isBlank();
    }
}
