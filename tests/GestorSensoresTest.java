import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GestorSensoresTest {

    private GestorSensores gestor;

    @BeforeEach
    void preparar() {
        gestor = new GestorSensores();
    }

    @Test
    void comprobarRegistroSensor() {
        Sensor sensor = new Sensor(
                "S001", "Temperatura", "Térmico", "Salón");

        assertTrue(gestor.registrarSensor(sensor));
    }

    @Test
    void comprobarRegistroDuplicado() {
        Sensor sensor = new Sensor(
                "S001", "Temperatura", "Térmico", "Salón");

        gestor.registrarSensor(sensor);

        assertFalse(gestor.registrarSensor(sensor));
    }

    @Test
    void comprobarRegistroInvalido() {
        Sensor sensor = new Sensor(
                "", "Temperatura", "Térmico", "Salón");

        assertFalse(gestor.registrarSensor(sensor));
    }

    @Test
    void comprobarBusquedaSensor() {
        Sensor sensor = new Sensor(
                "S001", "Temperatura", "Térmico", "Salón");

        gestor.registrarSensor(sensor);

        assertNotNull(gestor.buscarSensor("S001"));
        assertNull(gestor.buscarSensor("S999"));
    }

    @Test
    void comprobarListadoSensores() {
        Sensor sensor = new Sensor(
                "S001", "Temperatura", "Térmico", "Salón");

        gestor.registrarSensor(sensor);

        assertEquals(1, gestor.listarSensores().size());
    }

    @Test
    void comprobarActualizacionValor() {
        Sensor sensor = new Sensor(
                "S001", "Temperatura", "Térmico", "Salón");

        gestor.registrarSensor(sensor);

        assertTrue(gestor.actualizarValor("S001", "23.5"));
        assertEquals(23.5, sensor.getValor(), 0.001);
    }

    @Test
    void comprobarRechazoValoresInvalidos() {
        Sensor sensor = new Sensor(
                "S001", "Temperatura", "Térmico", "Salón");

        gestor.registrarSensor(sensor);

        assertFalse(gestor.actualizarValor("S001", "abc"));
        assertFalse(gestor.actualizarValor("S001", ""));
        assertFalse(gestor.actualizarValor("S001", "Infinity"));
        assertFalse(gestor.actualizarValor("S001", "NaN"));
    }

    @Test
    void comprobarActualizacionSensorInexistente() {
        assertFalse(gestor.actualizarValor("S999", "20.0"));
    }
}
