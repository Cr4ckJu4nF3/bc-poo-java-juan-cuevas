package semana01;

public class OrthopedicAppointment {
    // Atributos
    String appointmentCode;
    String diagnosis;
    String treatment;

    // Constructor
    public OrthopedicAppointment(String appointmentCode, String diagnosis, String treatment) {
        this.appointmentCode = appointmentCode;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
    }

    // Método
    public void showInfo() {
        System.out.println("Código: " + appointmentCode);
        System.out.println("Diagnóstico: " + diagnosis);
        System.out.println("Tratamiento: " + treatment);
        System.out.println("----------------------------------");
    }
}
