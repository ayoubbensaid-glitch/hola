package tema3;
import java.util.Scanner;

public class PruebaFigura {

public static void main(String[] args) {
int opcion;
Scanner teclado = new Scanner (System.in);
do { 
   opcion = mostrarMenu(teclado);
   if (opcion != 4){
      System.out.print ("Introduzca la coordenada x del centro: ");
      double x = teclado.nextDouble();
      System.out.print ("Introduzca la coordenada y del centro: ");
      double y = teclado.nextDouble();
   switch (opcion)
	   {  case 1:
	         System.out.print ("Introduzca el lado 1 del triángulo: ");
        	 double lado1 = teclado.nextDouble();
	         System.out.print ("Introduzca el lado 2 del triángulo: ");
        	 double lado2 = teclado.nextDouble();
        	 System.out.print ("Introduzca el lado 3 del triángulo: ");
        	 double lado3 = teclado.nextDouble();
        	 Triangulo t = new Triangulo(x, y, "rojo", lado1, lado2, lado3);
        	 System.out.println ("El perímetro es " + t.perimetro());
        	 System.out.println ("El área es " + t.area());
        	 break;
         case 2:
	         System.out.print ("Introduzca la base del rectángulo: ");
        	 double base = teclado.nextDouble();
	         System.out.print ("Introduzca la altura del rectángulo: ");
        	 double altura = teclado.nextDouble();
        	 Rectangulo r = new Rectangulo(x, y, "rojo", base, altura);
        	 System.out.println ("El perímetro es " + r.perimetro());
        	 System.out.println ("El área es " + r.area());
        	 break;
         case 3:
	         System.out.print ("Introduzca el lado del cuadrado: ");
        	 double lado = teclado.nextDouble();
	         Cuadrado c = new Cuadrado(x, y, "rojo", lado);
	         System.out.println ("El perimetro es " + c.perimetro());
	         System.out.println ("El area es " + c.area());
	         break;
        }
   }
}while (opcion != 4); 
teclado.close();
}

public static int mostrarMenu(Scanner teclado){
int opcion;
System.out.println ("1) Triángulo");
System.out.println ("2) Rectángulo");
System.out.println ("3) Cuadrado");
System.out.println ("4) Salir");
do {
    System.out.print ("Introduzca una opcion (1-4): ");
    opcion = teclado.nextInt();
    if (opcion < 1 || opcion > 4)
	   System.out.println ("Debe introducir un número entre 1 y 4");
   } while (opcion < 1 || opcion > 4);
return opcion;
}
}
