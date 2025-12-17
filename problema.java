import java.util.Scanner;

public class Ejercicio1{
    public static void main(String[] args) {
        /* Leer un número y mostrar su cuadrado, repetir el proceso hasta
        que se introduzca un número negativo.      */
        Scanner sc = new Scanner(System.in);
        System.out.print("Escriba un número > ");
        /*int num = sc.nextInt();
        while(num >= 0){
            System.out.print("Cuadrado > " + num*num);
            System.out.print("\nEscriba un número > ");
            num = sc.nextInt();
        }*/
        int num;
        while((num=sc.nextInt()) >= 0){
            System.out.print("Cuadrado > " + num*num);
            System.out.print("\nEscriba un número > ");
        }
    }
}
