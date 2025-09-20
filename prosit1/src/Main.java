import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        produit p1=new produit(1021,"lait","delice",0, java.time.LocalDate.now());
        produit p2=new produit(2510,"Yaourt","Vitalait",0, java.time.LocalDate.now());
        produit p3=new produit(3250,"tomate","Sicam",1200, java.time.LocalDate.now());

        p1.afficher(p1);
        p2.afficher(p2);
        p3.afficher(p3);

        p1.prix=0.700f;
        System.out.println("le produit 1 modifie est :");
        p1.afficher(p1);




        p2.prix=0.500f;
        System.out.println("le produit 2 modifie est :");
        p1.afficher(p2);

        System.out.println("tostring");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

    }
}