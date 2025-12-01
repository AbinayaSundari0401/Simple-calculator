import java.util.*;
public class SimpleCalculator {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        int ans=0;
        while(true){
            char ch=in.next().charAt(0);
            if(ch=='+'||ch=='-'||ch=='*'||ch=='/'||ch=='%')
                {
                System.out.print("Enter a num1: ");
                int num1=in.nextInt();
                System.out.print("Enter a num2: ");
                int num2=in.nextInt();
                if(ch=='+'){
                     ans=num1+num2;
                }
                if(ch=='-'){
                    ans=num1-num2;
                }
                if(ch=='*'){
                    ans=num1*num2;
                }
                if(ch=='/')
                    if(num2!=0){
                        ans=num1/num2;
                    }
                if(ch=='%'){
                    ans=num1%num2;
                }
            }
            else if(ch=='x'||ch=='X')
                break;
            else
                System.out.println("Invalid input");
           System.out.println(ans);

            
        }
        
    }
}
