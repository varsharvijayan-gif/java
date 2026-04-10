import java.util.Scanner;
class gift {
    public static void main(String arg[]) {
        System.out.println("Enter ur marks:");
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();
        if(marks>35) {
            System.out.println("Videogame for u");
        }
        else if(marks>65) {
            System.out.println("iphone for u");
        }
        else if(marks>95) {
            System.out.println("macbook for u");
        }


    }

}