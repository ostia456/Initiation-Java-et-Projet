import java.util.Scanner;
public class facto{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Entrez : ");
        int n=sc.nextInt();
        int facto=1;
        int a=n;
        int i=0;
        while(a!=0){
            facto=facto*a;
            i+=1;
            a=n-i;
        }
        System.out.print("Le factoriel est : "+ facto);

    }

    
}