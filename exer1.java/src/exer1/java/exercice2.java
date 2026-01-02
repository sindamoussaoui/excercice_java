package exer1.java;

public class exercice2{

    public static void main(String[] args) {

        // 1) Assign sum and increment x
        int x = 5;
        int y = 3;
        int z = x++ + y;

        // 2) Test 
        int compteur = 12;
        if (compteur > 10) {
            System.out.println("compteur is greater than 10");
        }

        // 3) Decrement x and subtract from total
        int total = 20;
        total -= --x;

        // 4) Remainder (two ways)
        int q = 17;
        int diviseur = 5;
        q = q % diviseur;
        q %= diviseur;//2 

        // 5 → 9) Sum from 1 to 10
        int somme;
        int x2;

        x2 = 1;
        somme = 0;

        while (x2 < 11) {
            somme += x2;
            x2++;
        }

        System.out.println("la somme vaut : " + somme);
    }


}
