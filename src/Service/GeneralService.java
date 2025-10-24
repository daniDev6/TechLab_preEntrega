package Service;

import java.util.Scanner;

public class GeneralService {
    Scanner scanner = new Scanner(System.in);
    //evalua si se ingreso un numero
    public int ingresarEntero(String msj){
        System.out.println(msj);
        do{
            try{
                int num = scanner.nextInt();
                return num;

            }catch (Exception e){
                System.out.println("e"+e.getMessage());
                System.out.println("Debe ingresar un numero entero");
                scanner.nextLine();
            }
        }while (true);

    }
    //double
    public double ingresarNumeroDouble(String msj){
        System.out.println(msj);
        do{
            try{
                double num = scanner.nextDouble();
                return num;

            }catch (Exception e){
                System.out.println("e"+e.getMessage());
                System.out.println("Debe ingresar un numero");
                scanner.nextLine();

            }
        }while (true);

    }
}
