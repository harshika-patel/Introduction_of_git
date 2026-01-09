package Dec;

import java.util.Scanner;

public class factorial {
    public static  void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter your nop which you desired for factorial");
        int n=scanner.nextInt();
        int mul=1;
        for(int i=1;i<=n;i++)
        {
            mul=mul*i;

        }
        System.out.println(mul);
    }
}
