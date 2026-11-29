public class Main {

        public static void main(String[] args) {

                GestorSensores gestor = new GestorSensores();

                System.out.println("=== SMARTTECNOHOUSE ===");

                System.out.println("\n--- COMPROBACIÓN DE LISTADO VACÍO ---");

                if (gestor.listarSensores().isEmpty()) {
                        System.out.println("No existen sensores registrados.");
                }

                Sensor sensor1 = new Sensor(
                                "S001", "Temperatura", "Térmico", "Salón");

                Sensor sensor2 = new Sensor(
                                "S002", "Humedad", "Ambiental", "Cocina");

                System.out.println("\n--- REGISTRO DE SENSORES ---");

                System.out.println("Registro S001: "
                                + gestor.registrarSensor(sensor1));

                System.out.println("Registro S002: "
                                + gestor.registrarSensor(sensor2));

                System.out.println("\n--- CONTROL DE DUPLICADOS ---");

                System.out.println("Registro duplicado S001: "
                                + gestor.registrarSensor(sensor1));

                System.out.println("\n--- VALIDACIÓN DE CAMPOS ---");

                Sensor sensorInvalido = new Sensor(
                                "", "Movimiento", "Presencia", "Pasillo");

                System.out.println("Registro incorrecto: "
                                + gestor.registrarSensor(sensorInvalido));

                System.out.println("\n--- LISTADO DE SENSORES ---");

                for (Sensor sensor : gestor.listarSensores()) {
                        System.out.println(sensor);
                }

                System.out.println("\n--- CONSULTA DE SENSORES ---");

                Sensor encontrado = gestor.buscarSensor("S001");

                if (encontrado != null) {
                        System.out.println(encontrado);
                } else {
                        System.out.println("Sensor no encontrado.");
                }

                if (gestor.buscarSensor("S999") == null) {
                        System.out.println("Sensor S999 no encontrado.");
                }
        }
}
