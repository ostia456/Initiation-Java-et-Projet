import java.util.Scanner;
public class presentation{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Je commence JAVA");
        System.out.print("Nom: ");
        String nom=sc.nextLine();
        System.out.print("Age  ");
        int age=sc.nextInt();
        System.out.print("Taille  ");
        float tail=sc.nextFloat();
        
        System.out.println("Je me nomme " + nom + "  j'ai " + age + " ans et je mesure " + tail + " m.");
    }
}