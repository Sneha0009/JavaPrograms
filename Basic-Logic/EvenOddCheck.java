import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        System.out.println("Enter a number - ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num%2 == 0){
             System.out.println("Number is even no");
        }else{
             System.out.println("Number is odd no");
        }
    }
}
