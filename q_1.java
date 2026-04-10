import java.util.Scanner;
class demo {
    public static void main(String[] args) {
       System.out.println("Enter 3 values:");
      
       Scanner sc = new Scanner(System.in);
       int a = sc.nextInt();
       int b = sc.nextInt();
       int c = sc.nextInt();
       int d = a * b * c;
       System.out.println("d = " + d);
       int e = a + b + c;
       System.out.println(e);
       int result = d/e;
       System.out.println(result);
      
    }
}