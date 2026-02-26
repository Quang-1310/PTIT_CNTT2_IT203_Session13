package BTH;

import java.util.ArrayList;

public class PatientManager {
    private ArrayList<Patient> patients = new ArrayList<>();

    public void addPatient(Patient patient) {
        patients.add(patient);
        System.out.println("Thêm bệnh nhân thành công!");
    }

    public void removePatient(int patientId) {
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId() == patientId) {
                patients.remove(i);
                System.out.println("Xóa bệnh nhân thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy bệnh nhân!");
    }

    public void updatePatient(int patientId, Patient updatedPatient) {
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId() == patientId) {
                patients.set(i, updatedPatient);
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy bệnh nhân!");
    }

    public void searchPatientByName(String name) {
        boolean found = false;
        for (Patient patient : patients) {
            if (patient.getName().equalsIgnoreCase(name)) {
                System.out.println(patient);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy bệnh nhân!");
        }
    }

    public void sortPatientsByAge() {
        for (int i = 0; i < patients.size(); i++) {
            for (int j = i + 1; j < patients.size(); j++) {
                if (patients.get(i).getAge() > patients.get(j).getAge()) {
                    Patient temp = patients.get(i);
                    patients.set(i, patients.get(j));
                    patients.set(j, temp);
                }
            }
        }
        System.out.println("Đã sắp xếp theo tuổi!");
    }

    public void sortPatientsByName() {
        for (int i = 0; i < patients.size(); i++) {
            for (int j = i + 1; j < patients.size(); j++) {
                if (patients.get(i).getName()
                        .compareToIgnoreCase(patients.get(j).getName()) > 0) {
                    Patient temp = patients.get(i);
                    patients.set(i, patients.get(j));
                    patients.set(j, temp);
                }
            }
        }
        System.out.println("Đã sắp xếp theo tên!");
    }

    public void displayPatients() {
        if (patients.isEmpty()) {
            System.out.println("Danh sách bệnh nhân rỗng!");
            return;
        }

        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }
}