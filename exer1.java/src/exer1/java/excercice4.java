package exer1.java;
import java.util.Scanner;
public class excercice4 {


	public class Exercice4 {

	    public static void main(String[] args) {

	        // Create Scanner object
	        Scanner clavier = new Scanner(System.in);

	        // Ask the user to enter two integers
	        System.out.print("Entrer la premiere valeur : ");
	        int x = clavier.nextInt();

	        System.out.print("Entrer la deuxieme valeur : ");
	        int y = clavier.nextInt();

	        // Find the maximum using Math.max
	        int max = Math.max(x, y);

	        // Display the result
	        System.out.println("Le maximum est : " + max);

	        // Close the scanner
	        clavier.close();
	    }
	

	}

}
