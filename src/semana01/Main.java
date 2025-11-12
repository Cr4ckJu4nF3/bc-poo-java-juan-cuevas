package semana01;

public class Main {
    public static void main(String[] args) {
        OrthopedicAppointment a1 = new OrthopedicAppointment("ORTHO-001", "Fractura de Tibia", "Yeso e inmovilización");
        OrthopedicAppointment a2 = new OrthopedicAppointment("ORTHO-002", "Esguince de Tobillo", "Fisioterapia");
        OrthopedicAppointment a3 = new OrthopedicAppointment("ORTHO-003", "Desgarro Meniscal", "Cirugía Artroscópica");
        OrthopedicAppointment a4 = new OrthopedicAppointment("ORTHO-004", "Lumbalgia Crónica", "Terapia y Analgésicos");
        OrthopedicAppointment a5 = new OrthopedicAppointment("ORTHO-005", "Tendinitis de Hombro", "Reposo y Antiinflamatorios");

        a1.showInfo();
        a2.showInfo();
        a3.showInfo();
        a4.showInfo();
        a5.showInfo();
    }
}
