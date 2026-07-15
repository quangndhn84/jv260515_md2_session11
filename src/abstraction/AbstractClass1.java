package abstraction;

public abstract class AbstractClass1 implements I3{
    /*
    * 2 option:
    *   - Có thể triển khai các phương thức trừu tượng I3
    *   - Kế thừa các phương thức trừu tượng I3
    * */

    @Override
    public void add() {
        System.out.println("Triển khai phương thức add");
    }
}
