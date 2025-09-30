import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

/*
    //Ejercicio 1

        Scanner scanner = new Scanner(System.in);
        boolean Negativo = false;

        for (int i = 0; i < 5; i++) {

            System.out.println("Introuce un número : ");
            int numero = scanner.nextInt();

            if (numero < 0){
                Negativo = true;
            }
        }
        if (Negativo) {
            System.out.println("Se ha intrducido número negativo");
        }else{
            System.out.println("No se ha introducido número negativo");
        }

*/
/*
    //Ejercicio 2 :

        Scanner scanner = new Scanner(System.in);
        int numero;
        System.out.println("Introduce números (termina con -1) : ");
        numero = scanner.nextInt();

        while (numero != -1){
            if (numero % 3 == 0) {
                System.out.println("Es múltiplo de 3");
            }else{
                System.out.println("No es múltiplo de 3");
            }
            numero = scanner.nextInt();
        }
        System.out.println("Programa finalizado");
        scanner.close();
*/
/*    //Ejercicio 3 :

        Scanner sc = new Scanner(System.in);
        int[] numeros = {1, 2, 3, 4, 5};

        System.out.println("Números en orden inverso : ");
        for (int i = numeros.length-1; i >= 0; i--) {
            System.out.println(numeros[i]);

        }
    }
}
*/
        //Ejercicio 4 :

        String palabra = "sugus";
        char[]caracteres = palabra.toCharArray();
        for (int i = 0; i < caracteres.length; i++) {
            System.out.println(caracteres[caracteres.length-i-1]);
        }





    }
}


















