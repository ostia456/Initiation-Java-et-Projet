import java.util.Scanner;
public class mini_calculatrice {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("a: ");
        float a=sc.nextFloat();
        System.out.print("b: ");
        float b=sc.nextFloat();

        System.out.println("Opération à éffectuer");
        System.out.println("1- Addiction ");
        System.out.println("2- Soustraction ");
        System.out.println("3- Multiplication ");
        System.out.println("4- Division ");

        System.out.print("Quelles opération choisissez vous ? (1, 2 3 ou 4) ");
        int choix=sc.nextInt();

        if (choix==1) {
            float calc=a+b;
            System.out.print("Résultat oprération: " + calc );
        }
        if (choix==2) {
            float calc=a-b;
            System.out.print("Résultat oprération: " + calc );
        }

        if (choix==3) {
            float calc=a*b;
            System.out.print("Résultat oprération: " + calc );
        }
        if (choix==4) {
            if (b!=0){
                float calc=a/b;
                System.out.print("Résultat oprération: " + calc );
        }
            else{
                System.out.print("la valeur du diviseur(b) doit etre non nulle" );
            }

            }
        

        

    }
}
