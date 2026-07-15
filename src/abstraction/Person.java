package abstraction;

import java.util.Scanner;

//Abstract class - Lớp trừu tượng
public abstract class Person {
    /*
    * Bao gồm:
    * 1. Các thuộc tính, constructor, method --> Class Implement
    * 2. Phương thức trừu tượng:
    *   - Phương thức không có thân (không có phần triển khai)
    *   - Khai báo với từ khóa abstract: Access Modifier + abstract + ReturnData + MethodName(Params)
    * Trong lớp triển khai có chứa được phương thức trừu tượng không?
    * */
    private String name;
    private int age;
    private String address;

    public Person() {
    }

    public Person(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    //Implement Method: phương thức thực thi
    public void hello(){
        System.out.println("Hello");
    }
    //Phương thức trừu tượng
    public abstract void inputData(Scanner scanner);
    public abstract void displayData();
    // Abstract Class = Implement Class + abtract method
    /*
    * Ứng dụng trong thiết kế các lớp trong ứng dụng
    * - Lớp trừu tượng cao nhất: 2 phương thức trừu tượng input và display
    * - Lớp trừu tượng cấp 1 cấp module kế thừa lớp cao nhất:
    *       + Lớp hàng hóa: phương thức trừu tượng doanh thu
    *       + Báo cáo: phương thức trừu tượng in báo cáo
    * - Lớp thực thi sẽ kế thừa các lớp trừu tượng cấp 1
    *
    * */
}
