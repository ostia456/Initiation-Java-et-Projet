import java.util.Scanner;
public class moyenne {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Note 1 : ");
        float a=sc.nextFloat();
        System.out.print("Note 2 : ");
        float b=sc.nextFloat();
        System.out.print("Note 3 : ");
        float c=sc.nextFloat();
        float moy=(a+b+c)/3;
        String note;
        if (moy<10){
            note="exclu";
        }
        else{
            note="admis";
        }
        System.out.print("Moyenne: " + moy+ " Resultat : "+ note);
        
    }
}
