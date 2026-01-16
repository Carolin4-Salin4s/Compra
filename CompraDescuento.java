import java.util.Scanner;
public class CompraDescuento{
    public static void main(String[] args){
       
       Scanner scanner = new Scanner(System.in);
       final double DISCOUNT = 0.9; 
       double produt1;
       double product2;
       double product3;
       double product4;
       double product5;
       double plus;

       System.out.printl("Dime el primer precio: ");
       product1 = scanner.nextDouble();
       System.out.printl("Dime el segundo precio: ");
       product2 = scanner.nextDouble();
        System.out.printl("Dime el tercer precio: ");
       product3 = scanner.nextDouble();
        System.out.printl("Dime el cuarto precio: ");
       product4 = scanner.nextDouble();
        System.out.printl("Dime el quinto precio: ");
       product5 = scanner.nextDouble();

       plus = (product1+product2+product3+product4+product5)*DISCOUNT;

        System.out.printl("Tu total con el 10% de descuento es: "+plus);
       



        }

    }
