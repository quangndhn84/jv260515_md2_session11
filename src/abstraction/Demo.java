package abstraction;

import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        //Khởi tạo đối tượng sinh viên
        Person student = new Student();
        student.displayData();
        //Có thể khởi tạo đối tượng trực tiếp từ lớp trừu tượng không?
        //--> Chỉ có thể khởi tạo gián tiếp đối tượng từ lớp trừu tượng
        Person person = new Person() {
            @Override
            public void inputData(Scanner scanner) {

            }

            @Override
            public void displayData() {

            }
        };
        //Khởi tạo đối tượng gián tiếp từ Interface
        IPerson person1 = new IPerson() {
            @Override
            public void inputData(Scanner scanner) {

            }

            @Override
            public void displayData() {

            }
        };
    }
}
