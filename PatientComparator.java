import java.util.Comparator;

public class PatientComparator implements Comparator<Patient> {
    @Override
    public int compare(Patient a, Patient b) {

        if (a.severity != b.severity)
            return a.severity - b.severity;

        return a.arrivalTime - b.arrivalTime;
    }
}