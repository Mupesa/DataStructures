

interface Add {
    int sum(int a, int b);
}

public class Main {
    static int mult(int a, int b) {
        return a>b? a+b:b*a;
    }

    public static void main(String[] args) {
        Add addition = (a, b) -> a + b;
        System.out.println("The sum is :" + addition.sum(5, 9));

      System.out.println(  mult(7,4));
    }
} 