package BTH;

import java.util.Scanner;

public class MainMenu {

    public static void displayMenu(){
        System.out.println("============ Menu ===========");
        System.out.println("1. Thêm bệnh nhân (Create)");
        System.out.println("2. Xóa bệnh nhân (Delete)");
        System.out.println("3. Cập nhật thông tin bệnh nhân (Update)");
        System.out.println("4. Tìm kiếm bệnh nhân (Search)");
        System.out.println("5. Sắp xếp bệnh nhân (Sort)");
        System.out.println("6. Hiển thị danh sách bệnh nhân (Display)");
        System.out.println("7. Kết thúc chương trình");
        System.out.println("==============================");
    }

    public static void handleMenuSelection(){
        Scanner scanner = new Scanner(System.in);
        int choice;
        PatientManager patientManager = new PatientManager();

        do {
            displayMenu();
            System.out.print("Nhập lựa chọn: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nhập tên: ");
                    String name = scanner.nextLine();

                    System.out.print("Nhập tuổi: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nhập giới tính: ");
                    String sex = scanner.nextLine();

                    System.out.print("Nhập bệnh lý: ");
                    String pathology = scanner.nextLine();

                    Patient newPatient = new Patient(id, name, age, sex, pathology);
                    patientManager.addPatient(newPatient);
                    break;

                case 2:
                    System.out.print("Nhập ID bệnh nhân cần xóa: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();
                    patientManager.removePatient(deleteId);
                    break;

                case 3:
                    System.out.print("Nhập ID bệnh nhân cần cập nhật: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nhập tên mới: ");
                    String newName = scanner.nextLine();

                    System.out.print("Nhập tuổi mới: ");
                    int newAge = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nhập giới tính mới: ");
                    String newSex = scanner.nextLine();

                    System.out.print("Nhập bệnh lý mới: ");
                    String newPathology = scanner.nextLine();

                    Patient updatedPatient = new Patient(updateId, newName, newAge, newSex, newPathology);
                    patientManager.updatePatient(updateId, updatedPatient);
                    break;

                case 4:
                    System.out.print("Nhập tên bệnh nhân cần tìm: ");
                    String searchName = scanner.nextLine();
                    patientManager.searchPatientByName(searchName);
                    break;

                case 5:
                    System.out.println("1. Sắp xếp theo tuổi");
                    System.out.println("2. Sắp xếp theo tên");
                    System.out.print("Chọn kiểu sắp xếp: ");
                    int sortChoice = scanner.nextInt();
                    scanner.nextLine();

                    if (sortChoice == 1) {
                        patientManager.sortPatientsByAge();
                    } else if (sortChoice == 2) {
                        patientManager.sortPatientsByName();
                    } else {
                        System.out.println("Lựa chọn không hợp lệ!");
                    }
                    break;

                case 6:
                    patientManager.displayPatients();
                    break;

                case 7:
                    System.out.println("Kết thúc chương trình...");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 7);

        scanner.close();
    }

    public static void main(String[] args) {
        handleMenuSelection();
    }
}