import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

public class Appointment implements Serializable {
    /*
     * Represents an appointment in the hospital management system.
     * The class provides methods to store an appointment
     * to a file, read appointments from a file, display appointments, and update or
     * delete appointments in the file.
     * 
     * It interacts with the Patient and Doctor
     * classes by holding references to instances of these classes, allowing it to
     * represent the relationship between a patient and a doctor for a specific
     * appointment date. 
     * 
     * Appointment class is responsible for managing appointment-related
     * data and operations, while the Patient and Doctor classes manage their
     * respective data and operations.
     */
    private static final long serialVersionUID = 1L;
    private static final String FILE_NAME = "appointments.ser";

    private LocalDate date;
    private Patient patient;
    private Doctor doctor;

    public Appointment() {
    }

    public Appointment(LocalDate date, Patient patient, Doctor doctor) {
        this.date = date;
        this.patient = patient;
        this.doctor = doctor;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public void display() {
        System.out.println(this);
    }

    public void storeAppointmentToFile() {
        ArrayList<Appointment> appointments = readAppointmentsFromFile();
        appointments.add(this);
        saveAppointmentsToFile(appointments);
    }

    public static ArrayList<Appointment> readAppointmentsFromFile() {
        ArrayList<Appointment> appointments = new ArrayList<>();

        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            Object object = inputStream.readObject();
            if (object instanceof ArrayList<?> objectList) {
                for (Object item : objectList) {
                    if (item instanceof Appointment appointment) {
                        appointments.add(appointment);
                    }
                }
            }
        } catch (FileNotFoundException | EOFException exception) {
            return appointments;
        } catch (IOException | ClassNotFoundException exception) {
            System.out.println("Unable to read appointment records: " + exception.getMessage());
        }

        return appointments;
    }

    public static void displayAppointmentsFromFile() {
        ArrayList<Appointment> appointments = readAppointmentsFromFile();

        if (appointments.isEmpty()) {
            System.out.println("No appointment records found.");
            return;
        }

        for (Appointment appointment : appointments) {
            appointment.display();
        }
    }

    public static void saveAppointmentsToFile(ArrayList<Appointment> appointments) {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            outputStream.writeObject(appointments);
        } catch (IOException exception) {
            System.out.println("Unable to save appointment records: " + exception.getMessage());
        }
    }

    public static boolean deleteAppointmentFromFile(Appointment appointmentToDelete) {
        ArrayList<Appointment> appointments = readAppointmentsFromFile();
        boolean removed = appointments.remove(appointmentToDelete);

        if (removed) {
            saveAppointmentsToFile(appointments);
        }

        return removed;
    }

    public static boolean updateAppointmentInFile(Appointment oldAppointment, Appointment updatedAppointment) {
        ArrayList<Appointment> appointments = readAppointmentsFromFile();
        int index = appointments.indexOf(oldAppointment);

        if (index == -1) {
            return false;
        }

        appointments.set(index, updatedAppointment);
        saveAppointmentsToFile(appointments);
        return true;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "date=" + date +
                ", patient=" + patient +
                ", doctor=" + doctor +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Appointment that = (Appointment) object;
        return Objects.equals(date, that.date) && Objects.equals(patient, that.patient)
                && Objects.equals(doctor, that.doctor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, patient, doctor);
    }
}