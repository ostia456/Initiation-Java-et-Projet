import java.util.Scanner;

public class exo1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Nom: ");
        String nom=sc.nextLine();

        System.out.print("Age: ");
        int age=sc.nextInt();

        System.out.print("tail: ");
        float tail=sc.nextFloat();

        System.out.println("Je m'appelle " + nom + ", j'ai " + age + " ans, je mesure " + tail + " m");

    }
}
