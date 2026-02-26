package XuatSac;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class PatientMain {
    static ArrayList<Patient> listPatient = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int choice;
        do {
            System.out.print("""
                    1.Tiếp nhận bệnh nhân.
                    2.Cập nhật chuẩn đoán.
                    3.Xuất viện
                    4.Sắp xếp danh sách bệnh nhân
                    5.Hiển thị danh sách bệnh nhân
                    6.Thoát
                    """);
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    System.out.print("Nhập id: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập tuổi: ");
                    int age = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập chẩn đoán: ");
                    String diagnosis = sc.nextLine();

                    addPatient(new Patient(id, name, age, diagnosis));
                    break;
                case 2:
                    System.out.print("Nhập ID bệnh nhân để cập nhật chẩn đoán: ");
                    String Id = sc.nextLine();
                    updateDiagnosis(Id);
                    break;
                case 3:
                    System.out.print("Nhập ID bệnh nhân để xuất viện: ");
                    String ID = sc.nextLine();
                    dischargedHospital(ID);
                    break;
                case 4:
                    sortPatients();
                    break;
                case 5:
                    displayPatient();
                    break;
                case 6:
                    break;

            }
        }while(choice != 6);
    }

    public static void addPatient(Patient newPatient){
        if(newPatient.getFullName().isBlank() || newPatient.getAge() <= 0 || newPatient.getDiagnosis().isBlank()){
            System.out.println("Thông tin bệnh nhân không hợp lệ");
            return;
        }
        listPatient.add(newPatient);
        System.out.println("Thêm bệnh nhân thành công.");
    }

    public static void updateDiagnosis(String id){
        for(Patient element : listPatient){
            if(element.getId().equals(id)){
                System.out.print("Nhập chuẩn đoán mới: ");
                String newDiagnosis = sc.nextLine();
                element.setDiagnosis(newDiagnosis);
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy bệnh nhân có ID: " + id);
    }

    public static void dischargedHospital(String id){
        for(Patient element : listPatient){
            if(element.getId().equals(id)){
                listPatient.remove(element);
                System.out.println("Bệnh nhân đã xuất viện thành công.");
                return;
            }
        }
        System.out.println("Không tìm thấy bệnh nhân có ID: " + id);
    }

    public static void sortPatients() {
        if (listPatient.isEmpty()) {
            System.out.println("Danh sách trống, không thể sắp xếp.");
            return;
        }

        // Sử dụng bộ so sánh kết hợp (Chaining Comparators)
        listPatient.sort(
                Comparator.comparingInt(Patient::getAge).reversed() // Tuổi cao xuống thấp
                        .thenComparing(Patient::getFullName)      // Nếu tuổi bằng nhau, tên A-Z
        );

        System.out.println("Danh sách bệnh nhân đã được sắp xếp");
    }

    public static void displayPatient(){
        if(listPatient.size() == 0){
            System.out.println("Danh sách bệnh nhân trống");
            return;
        }
        for(Patient element : listPatient){
            System.out.printf("ID: %s - Full name: %s - Age: %d - Diagnosis: %s\n", element.getId(), element.getFullName(), element.getAge(), element.getDiagnosis());
        }
    }

}
