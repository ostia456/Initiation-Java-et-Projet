import java.util.Scanner;
public class majeur_mineur {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Votre age : ");
        int age=sc.nextInt();

        if (0>age && age<18){
            System.out.print("Mineure ");
        }
        if ((0>age && age>18)) {
            System.out.print("Majeure ");
        }
        else{
            System.out.print("Entrée invalide ");

        }

    }
}
