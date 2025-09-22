import java.util.ArrayList;
import  java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Factorial
        System.out.println("Dame un numero entero: ");
        int Factorial = scanner.nextInt();
        int Res = 1;

        for (int i=1; i<= Factorial; i++){
            Res *= i;
        }

        System.out.println("Su factorial es de: " + Res);

        // 2. Adivina el numero
        Random rand = new Random();
        int randomNumber = rand.nextInt(101);
        System.out.println("Numero Random: " + randomNumber);

        int Resp=0;
        int Vidas=10;

        while (Vidas > 0 && Resp != randomNumber){
            System.out.println("Tienes " + Vidas + " Vidas");
            System.out.println("Adivina el numero: ");
            Resp = scanner.nextInt();
            if (Resp != randomNumber){
                System.out.println("Respuesta incorrecta");
                Vidas --;
                if (Vidas == 0){
                    System.out.println("Te has quedado sin vidas *PERDISTE*");
                }else{
                    System.out.println("Vidas restantes: " + Vidas);
                }
            }else{
                System.out.println("Adivinaste el numero GANASTE");
            }
        }

        //3. Suma de numeros

        System.out.println("Dame los numeros que quieras y los sumare hasta que me des un 0");
        int num = scanner.nextInt();
        int Resu = 0;

        while (num != 0){
             Resu += num;
             num = scanner.nextInt();
        }

        System.out.println("La suma de los numeros es de: " + Resu);

        //4. Mayores, menores y iguales a 0
        System.out.println("Dame la cantidad de numeros que desean ingresar: ");
        int cNumeros = scanner.nextInt();
        ArrayList<Integer> icero = new ArrayList<Integer>();
        ArrayList<Integer> mecero = new ArrayList<Integer>();
        ArrayList<Integer> macero = new ArrayList<Integer>();

        for (int i = 0; i < cNumeros ; i++){
            System.out.println("Dame un numero: ");
            int numero = scanner.nextInt();
            if (numero == 0){
                icero.add(numero);
            } else if (numero > 0) {
                macero.add(numero);
            }else{
                mecero.add(numero);
            }
        }

        for (Integer numeros : icero) System.out.println("Iguales a cero: " + numeros);
        System.out.println("Los numeros iguales a cero en total fueron: " + icero.size());
        for (Integer numeros : macero) System.out.println("Mayores a cero: " + numeros);
        System.out.println("Los numeros mayores a cero en total fueron: " + macero.size());
        for (Integer numeros : mecero) System.out.println("Menores a cero: " + numeros);
        System.out.println("Los numeros menores a cero en total fueron: " + mecero.size());

        //5. Detector de vocales
        System.out.println("Introduce un caracter: ");
        char caracter = scanner.next().charAt(0);

        if (caracter == 'a' || caracter == 'e' || caracter == 'i' || caracter == 'o' || caracter == 'u' || caracter == 'A' || caracter == 'E' || caracter == 'I' || caracter == 'O' || caracter == 'U') {
            System.out.println("VOCAL");
        } else {
            System.out.println("NO VOCAL");
        }

        //6. Numeros pares o impares
        ArrayList<Integer> pares = new ArrayList<>();
        ArrayList<Integer> impares = new ArrayList<>();

        System.out.println("Dame un numero: ");
        int num1 = scanner.nextInt();
        if ((num1 % 2) == 0){
            pares.add(num1);
        }else{
            impares.add(num1);
        }

        System.out.println("Dame otro numero: ");
        int num2 = scanner.nextInt();
        if ((num2 % 2) == 0){
            pares.add(num2);
        }else{
            impares.add(num2);
        }

        for (Integer numeros : pares) System.out.println("Los numeros pares son: " + numeros);
        for (Integer numeros : impares) System.out.println("Los numeros impares son: " + numeros);

        //7. Tabla de multiplicar
        System.out.println("Dame un numero para multiplicar");
        int mul = scanner.nextInt();

        for (int i = 1 ; i <= 10 ; i++){
            System.out.println(mul + " * " + i + " = " + (mul*i));
        }

        //8. Intervalos
        int linf = 0;
        int lisp = 1;

        do {
            System.out.println("Dame el limite inferior: ");
            linf = scanner.nextInt();
            System.out.println("Dame el limite superior: ");
            lisp = scanner.nextInt();
                if (linf > lisp){
                    System.out.println("El limite inferior debe ser menor al limite superior vuleve a  darme los limites. ");
                }
        } while (linf > lisp);

        System.out.println("Dame los numeros que quieras y los sumare hasta que me des un 0");

        int nLimites = 0;
        int sNume = 0;
        int fLimites = 0;
        int nume = scanner.nextInt();
        while (nume != 0){
            if (nume == linf || nume == lisp){
                 nLimites++;
            }else if ( nume > linf && nume < lisp){
                sNume += nume;
            }else{
                fLimites++;
            }
            nume = scanner.nextInt();
        }

        System.out.println("La suma de los numeros dentro de los limites es de: " + sNume );
        System.out.println("La cantidad de numeros que eran el mismo numero del limite fue de: " + nLimites );
        System.out.println("La cantidad de numeros por fuera de los limites fue de: " + fLimites );

        //9. Potencia sin operador

        System.out.println("Dame un numero real que sera la base (ej: 12,2): ");
        double real = scanner.nextDouble();
        System.out.println("Dame un numero entero que sea el exponente: ");
        int expo = scanner.nextInt();
        double resultae = real;
        for (int i = 1; i < expo; i++) resultae*=real;
        System.out.println("El resultado es de: " + resultae);

        //10. Tablas de 1,2,3,4 y 5

        System.out.println("Tabla de multiplicar del #1 al #5");
        for (int i = 1 ; i <= 5 ; i++){
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " * " + j + " = " + (i * j));
                System.out.println(" ");
            }
        }
    }
}