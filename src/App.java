import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        Files.deleteIfExists(Path.of("patients.dat"));
        Files.deleteIfExists(Path.of("doctors.dat"));
        Files.deleteIfExists(Path.of("appointments.dat"));

        Patient patientOne = new Patient(1, "Ali", 24, "Fever");
        Patient patientTwo = new Patient(2, "Sara", 29, "Headache");
        Doctor doctor = new Doctor(101, "Dr. Hassan", 45, "General Physician");

        patientOne.storePatientToFile();
        patientTwo.storePatientToFile();
        doctor.storeDoctorToFile();

        Appointment appointmentOne = new Appointment(LocalDate.now(), patientOne, doctor);
        Appointment appointmentTwo = new Appointment(LocalDate.now().plusDays(2), patientTwo, doctor);

        appointmentOne.storeAppointmentToFile();
        appointmentTwo.storeAppointmentToFile();

        ArrayList<Appointment> appointments = Appointment.readAppointmentsFromFile();

        System.out.println("Appointments scheduled for today:");
        for (Appointment appointment : appointments) {
            if (appointment.getDate().equals(LocalDate.now())) {
                appointment.display();
                appointment.setDate(appointment.getDate().plusDays(1));
            }
        }

        Appointment.saveAppointmentsToFile(appointments);

        System.out.println();
        System.out.println("All appointments after shifting today's appointments by one day:");
        Appointment.displayAppointmentsFromFile();
    }
}
