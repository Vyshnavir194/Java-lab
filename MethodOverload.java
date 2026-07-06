public class MethodOverload {

    void display(String text) {
        System.out.println("String: " + text);
    }

    void display(int num) {
        System.out.println("Integer: " + num);
    }

    public static void main(String[] args) {
        MethodOverload obj = new MethodOverload();

        obj.display("Hello");
        obj.display(100);
    }
}