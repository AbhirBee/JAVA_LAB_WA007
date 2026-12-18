import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class lab11_HospitalPatientRecordSystem {
    static class PatientRecord<T1, T2> {
        private final List<T1> patientIds = new ArrayList<>();
        private final List<T2> doctorsAssigned = new ArrayList<>();

        public void addRecord(T1 patientID, T2 doctorAssigned) {
            patientIds.add(patientID);
            doctorsAssigned.add(doctorAssigned);
        }

        public void displayRecord() {
            for (int i = 0; i < patientIds.size(); i++) {
                System.out.println((i + 1) + ". Patient ID: " + patientIds.get(i)
                        + " | Doctor Assigned: " + doctorsAssigned.get(i));
            }
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> alphanumericRecords = new PatientRecord<>();
        PatientRecord<String, String> numericIdRecords = new PatientRecord<>();
        System.out.print("1WA25CS007\n");
        System.out.print("Enter Alphanumeric Patient ID (e.g., P101): ");
        String alphaId = reader.readLine().trim();
        System.out.print("Enter Doctor Name: ");
        String alphaDoctor = reader.readLine().trim();
        alphanumericRecords.addRecord(alphaId, alphaDoctor);

        System.out.print("Enter Numeric Patient ID (e.g., 2045): ");
        String numericId = reader.readLine().trim();
        System.out.print("Enter Doctor Name: ");
        String numericDoctor = reader.readLine().trim();
        numericIdRecords.addRecord(numericId, numericDoctor);

        System.out.println("\n--- All Hospital Patient Records ---");
        alphanumericRecords.displayRecord();
        numericIdRecords.displayRecord();
    }
}
