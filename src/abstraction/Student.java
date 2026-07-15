package abstraction;

import java.util.Scanner;

public class Student extends Person {
    @Override
    public void inputData(Scanner scanner) {
        System.out.println("Triển khai phương thức trừu tượng inputData được khai báo trong lớp trừu tượng Person");
    }

    @Override
    public void displayData() {
        System.out.println("Triển khai phương thức trừu tượng displayData được khai báo trong lớp trừu tượng Person");
    }
}
