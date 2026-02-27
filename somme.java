import java.util.Scanner;;
public class somme {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Nombre 1");
        float a=sc.nextFloat();

        System.out.print("Nombre 2");
        float b=sc.nextFloat();
        
        float sum=a+b;
        System.out.print(a+ " + " +b+ " = "+ sum );

    }
    
}
