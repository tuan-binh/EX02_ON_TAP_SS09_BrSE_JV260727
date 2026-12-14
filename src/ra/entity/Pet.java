package ra.entity;

import java.util.Scanner;

public abstract class Pet {
    private String petId;
    private String petName;
    private int age;

    public Pet() {
    }

    public Pet(String petId, String petName, int age) {
        this.petId = petId;
        this.petName = petName;
        this.age = age;
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void inputData(Scanner scanner) {
        inputData(scanner, new Pet[0], 0);
    }

    // Truyền mảng và số phần tử đang dùng để kiểm tra mã trùng.
    public void inputData(Scanner scanner, Pet[] pets, int count) {
        while (true) {
            System.out.print("Nhập mã thú cưng (C/D và 3 chữ số): ");
            String id = scanner.nextLine().trim();
            if (!id.matches("[CD][0-9]{3}")) {
                System.out.println("Mã phải bắt đầu bằng C hoặc D, theo sau là 3 chữ số. Vui lòng nhập lại.");
                continue;
            }
            boolean duplicate = false;
            for (int i = 0; i < count; i++) {
                if (id.equals(pets[i].getPetId())) {
                    duplicate = true;
                    break;
                }
            }
            if (duplicate) {
                System.out.println("Mã thú cưng đã tồn tại. Vui lòng nhập lại.");
            } else {
                petId = id;
                break;
            }
        }
        while (true) {
            System.out.print("Nhập tên thú cưng (20-50 ký tự): ");
            String name = scanner.nextLine().trim();
            if (name.length() >= 20 && name.length() <= 50) {
                petName = name;
                break;
            }
            System.out.println("Tên thú cưng phải có từ 20 đến 50 ký tự. Vui lòng nhập lại.");
        }
        while (true) {
            System.out.print("Nhập tuổi thú cưng: ");
            String inputAge = scanner.nextLine().trim();
            if (inputAge.matches("[0-9]+")) {
                // Bỏ số 0 ở đầu để kiểm tra giới hạn int trước khi chuyển đổi.
                String number = inputAge.replaceFirst("^0+", "");
                if (!number.isEmpty() && (number.length() < 10
                        || (number.length() == 10 && number.compareTo("2147483647") <= 0))) {
                    age = Integer.parseInt(number);
                    break;
                }
            }
            System.out.println("Tuổi phải là số nguyên từ 1 đến 2147483647. Vui lòng nhập lại.");
        }
    }

    public void displayData() {
        System.out.printf("%-8s | %-50s | %-6d | %s%n",
                petId, petName, age, this instanceof Dog ? "Chó" : "Mèo");
    }

    public abstract void speak();
}
