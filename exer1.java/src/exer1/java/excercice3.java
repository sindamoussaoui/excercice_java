
package exer1.java;

public class excercice3 {

	

	    public static void main(String[] args) {

	        // 1) Create and initialize the array
	        int[] tableau = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

	        // 2) Calculate the sum of the array elements
	        int somme = 0;
	        for (int i = 0; i < tableau.length; i++) {
	            somme += tableau[i];
	        }

	        System.out.println("La somme des elements du tableau = " + somme);

	        // 3) Reverse the order of the array elements
	        int temp;
	        for (int i = 0; i < tableau.length / 2; i++) {
	            temp = tableau[i];
	            tableau[i] = tableau[tableau.length - 1 - i];
	            tableau[tableau.length - 1 - i] = temp;
	        }

	        // Display the reversed array
	        System.out.println("Tableau inverse :");
	        for (int i = 0; i < tableau.length; i++) {
	            System.out.print(tableau[i] + " ");
	            
	        }
	     // first commit

	    }
	}


