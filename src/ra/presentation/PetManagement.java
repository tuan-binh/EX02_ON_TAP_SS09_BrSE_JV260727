package ra.presentation;

import ra.entity.Cat;
import ra.entity.Dog;
import ra.entity.Pet;

import java.util.Scanner;

public class PetManagement {
    // count là số thú cưng thực tế, các phần tử từ count trở đi còn trống.
    private final Pet[] pets = new Pet[2000];
    private int count = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        new PetManagement().run(scanner);
        scanner.close();
    }

    private void run(Scanner scanner) {
        while (true) {
            System.out.println("\n*********************QUẢN LÝ THÚ CƯNG********************");
            System.out.println("1. Hiển thị danh sách thú cưng");
            System.out.println("2. Thêm thú cưng");
            System.out.println("3. Gọi tiếng kêu");
            System.out.println("4. Xóa thú cưng");
            System.out.println("5. Tìm thú cưng theo tên");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            if (!scanner.hasNextLine()) {
                return;
            }
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    displayPets();
                    break;
                case "2":
                    addPet(scanner);
                    break;
                case "3":
                    speak(scanner);
                    break;
                case "4":
                    deletePet(scanner);
                    break;
                case "5":
                    searchByName(scanner);
                    break;
                case "6":
                    System.out.println("Đã thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 6.");
            }
        }
    }

    private void displayHeader() {
        System.out.printf("%-8s | %-50s | %-6s | %s%n", "Mã", "Tên thú cưng", "Tuổi", "Loại");
    }

    private void displayPets() {
        if (count == 0) {
            System.out.println("Không có thú cưng để hiển thị.");
            return;
        }
        displayHeader();
        for (int i = 0; i < count; i++) {
            pets[i].displayData();
        }
    }

    private void addPet(Scanner scanner) {
        if (count == pets.length) {
            System.out.println("Mảng đã đầy, không thể thêm thú cưng.");
            return;
        }
        Pet pet;
        while (true) {
            System.out.print("Chọn loại thú cưng (1. Chó, 2. Mèo): ");
            String type = scanner.nextLine().trim();
            if (type.equals("1")) {
                pet = new Dog();
                break;
            }
            if (type.equals("2")) {
                pet = new Cat();
                break;
            }
            System.out.println("Loại không hợp lệ. Vui lòng chọn 1 hoặc 2.");
        }
        pet.inputData(scanner, pets, count);
        pets[count] = pet;
        count++;
        System.out.println("Thêm thú cưng thành công.");
    }

    private int findIndexById(Scanner scanner) {
        String id;
        do {
            System.out.print("Nhập mã thú cưng: ");
            id = scanner.nextLine().trim();
            if (!id.matches("[CD][0-9]{3}")) {
                System.out.println("Mã phải bắt đầu bằng C hoặc D, theo sau là 3 chữ số. Vui lòng nhập lại.");
            }
        } while (!id.matches("[CD][0-9]{3}"));
        for (int i = 0; i < count; i++) {
            if (pets[i].getPetId().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private void speak(Scanner scanner) {
        int index = findIndexById(scanner);
        if (index == -1) {
            System.out.println("Không tìm thấy thú cưng có mã này.");
            return;
        }
        pets[index].speak();
    }

    private void deletePet(Scanner scanner) {
        int index = findIndexById(scanner);
        if (index == -1) {
            System.out.println("Không tìm thấy thú cưng có mã này.");
            return;
        }
        // Dịch các phần tử phía sau sang trái để lấp vị trí vừa xóa.
        for (int i = index; i < count - 1; i++) {
            pets[i] = pets[i + 1];
        }
        count--;
        pets[count] = null;
        System.out.println("Xóa thú cưng thành công.");
    }

    private void searchByName(Scanner scanner) {
        String keyword;
        do {
            System.out.print("Nhập tên hoặc một phần tên cần tìm: ");
            keyword = scanner.nextLine().trim().toLowerCase();
            if (keyword.isEmpty()) {
                System.out.println("Tên tìm kiếm không được để trống.");
            }
        } while (keyword.isEmpty());
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (pets[i].getPetName().toLowerCase().contains(keyword)) {
                if (!found) {
                    displayHeader();
                }
                pets[i].displayData();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy thú cưng có tên phù hợp.");
        }
    }
}
