import java.util.Scanner;
class demo {
    public static void main(String[] args) {
       System.out.println("Enter 3 values:");
      
         Scanner sc = new Scanner(System.in);
         String str1 = sc.nextLine();
         int a = sc.nextInt();
         sc.nextLine();
         String str2 = sc.nextLine();
         System.out.println("You entered: " + str1);
         System.out.println("You entered: " + a);
         System.out.println("You entered: " + str2);

    }
}