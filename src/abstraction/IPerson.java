package abstraction;

import java.util.Scanner;

public interface IPerson {
//    public String name;
    //Chỉ gồm các hằng số + phương thức trừu tượng (Trước java 8)
    //public static final float PI = 3.14F;
    float PI = 3.14F;
    public abstract void inputData(Scanner scanner);
    //public abstract void displayData();
    void displayData();
//    public void hello(){
//
//    }
    /*
    * Lưu ý: Đa kế thừa chỉ xuất hiện khi có Interface
    *   - 1 lớp có thể kế thừa từ nhiều interface: implement
    *   - 1 interface kế thừa từ nhiều interface khác: extends
    *  Interface có độ trừu tượng 100% trước Java8: Interface --> Abstract Class --> Implement Class
    * */
}
