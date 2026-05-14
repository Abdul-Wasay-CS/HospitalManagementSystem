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

public class Patient extends Person implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String FILE_NAME = "patients.ser";

    private String illness;

    public Patient() {
    }

    public Patient(int id, String name, int age, String illness) {
        super(id, name, age);
        this.illness = illness;
    }

    public String getIllness() {
        return illness;
    }

    public void setIllness(String illness) {
        this.illness = illness;
    }

    @Override
    public void display() {
        System.out.println(this);
    }

    public void storePatientToFile() {
        ArrayList<Patient> patients = readPatientObjectsFromFile();
        patients.add(this);
        savePatientsToFile(patients);
    }

    /*
     * The data is stored as an ArrayList of Patient objects in the file. When
     * reading, we read the entire ArrayList and then filter out the Patient objects
     * to return a list of patients. This approach ensures that we can handle
     * multiple patient records in the file and maintain the integrity of the data
     * structure.
     */
    public static ArrayList<Patient> readPatientObjectsFromFile() {
        ArrayList<Patient> patients = new ArrayList<>();

        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            Object object = inputStream.readObject();
            if (object instanceof ArrayList<?> objectList) {
                for (Object item : objectList) {
                    if (item instanceof Patient patient) {
                        patients.add(patient);
                    }
                }
            }
        } catch (FileNotFoundException | EOFException exception) {
            return patients;
        } catch (IOException | ClassNotFoundException exception) {
            System.out.println("Unable to read patient records: " + exception.getMessage());
        }

        return patients;
    }

    /*
     * Since we already made the arraylist using readPatientObjectsFromFile()
     * method, we can just call that method to read the patients from the file and
     * then display them.
     * 
     * If someone has better idea, please open an isseue or a pull request to
     * improve this method.
     */
    public static void displayPatientObjectsFromFile() {
        ArrayList<Patient> patients = readPatientObjectsFromFile();

        if (patients.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }

        for (Patient patient : patients) {
            patient.display();
        }
    }

    public static void displayPatientsFromFile() {
        displayPatientObjectsFromFile();
    }

    public static void savePatientsToFile(ArrayList<Patient> patients) {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            outputStream.writeObject(patients);
        } catch (IOException exception) {
            System.out.println("Unable to save patient records: " + exception.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", illness='" + illness + '\'' +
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
        Patient patient = (Patient) object;
        return Objects.equals(illness, patient.illness);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), illness);
    }
}