import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;

public class Doctor extends Person implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String FILE_NAME = "doctors.ser";

    private String specialization;

    public Doctor() {
    }

    public Doctor(int id, String name, int age, String specialization) {
        super(id, name, age);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public void display() {
        System.out.println(this);
    }


    public void storeDoctorToFile() {
        ArrayList<Doctor> doctors = readDoctorObjectsFromFile();
        doctors.add(this);
        saveDoctorsToFile(doctors);
    }

    /*
     * The data is stored as an ArrayList of Doctor objects in the file. When
     * reading, we read the entire ArrayList and then filter out the Doctor objects
     * to return a list of doctors. This approach ensures that we can handle
     * multiple doctor records in the file and maintain the integrity of the data
     * structure.
     */
    public static ArrayList<Doctor> readDoctorObjectsFromFile() {
        ArrayList<Doctor> doctors = new ArrayList<>();

        /*
         * Since ArrayList is a generic class, we read the entire list from the file
         * and then check each item to see if it is an instance of Doctor before adding
         * it to the doctors list. This way, we can handle cases where the file might
         * contain other types of objects or be empty without causing a
         * ClassCastException.
         */
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            Object object = inputStream.readObject();
            if (object instanceof ArrayList<?> objectList) {
                for (Object item : objectList) {
                    if (item instanceof Doctor doctor) {
                        doctors.add(doctor);
                    }
                }
            }
        } catch (FileNotFoundException | EOFException exception) {
            return doctors;
        } catch (IOException | ClassNotFoundException exception) {
            System.out.println("Unable to read doctor records: " + exception.getMessage());
        }

        return doctors;
    }

    public static void displayDoctorObjectsFromFile() {
        ArrayList<Doctor> doctors = readDoctorObjectsFromFile();

        if (doctors.isEmpty()) {
            System.out.println("No doctor records found.");
            return;
        }

        for (Doctor doctor : doctors) {
            doctor.display();
        }
    }

    public static void displayDoctorsFromFile() {
        displayDoctorObjectsFromFile();
    }

    public static void saveDoctorsToFile(ArrayList<Doctor> doctors) {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            outputStream.writeObject(doctors);
        } catch (IOException exception) {
            System.out.println("Unable to save doctor records: " + exception.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", specialization='" + specialization + '\'' +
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
        if (!super.equals(object)) {
            return false;
        }
        Doctor doctor = (Doctor) object;
        return Objects.equals(specialization, doctor.specialization);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), specialization);
    }
}