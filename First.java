import java.util.Scanner;
public class First {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        System.out.println("Enter The Number");
        for(int i = 0; i < t; i++){
            int n = sc.nextInt();

            int count = 0;
            for(int div = 2; div * div <= n; div++){
                if(n % div == 0){
                count++;
                break;
            }
         }

            if(count == 0 && n > 1){
                System.out.println("The Number Is Prime");
            }
            else{
                System.out.println("The Number Is Not Prime");
            }

        }
        sc.close();

    }

}