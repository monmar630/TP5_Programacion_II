package ejercicio09;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Paciente paciente = new Paciente("Roberto Díaz", "OSDE");
        Profesional profesional = new Profesional("Dra. Claudia Pérez", "Cardiología");
        CitaMedica cita = new CitaMedica("2024-11-20", "15:00", paciente, profesional);
        
        System.out.println("Cita médica:");
        System.out.println("Paciente: " + cita.getPaciente().getNombre());
        System.out.println("Profesional: " + cita.getProfesional().getNombre());
        System.out.println("Fecha: " + cita.getFecha() + " - Hora: " + cita.getHora());
    }
}

