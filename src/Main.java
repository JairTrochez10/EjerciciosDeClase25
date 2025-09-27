import Clases.Operaciones;
public class Main {

    public static int suma(int a, int b) {
        return a + b;
    }
    public static int resta(int a, int b) {
        return a - b;
    }
    public static float mul(int a, int b) {
        return a * b;
    }
    public static float divi(int a, int b) {
        return a / b;
    }
    public static void mensaje(String msg) {
        System.out.println(msg);
    }

    public static void main(String[] args) {
        mensaje("Jair Trochez");
        System.out.print("\nSuma: "+ suma(1,2));
        System.out.print("\nResta: "+ resta(4,2));
        System.out.print("\nMultiplicacion: "+ mul(1,2));
        System.out.print("\nDivision: "+ divi(5,2));

        Operaciones op= new Operaciones();
        op.mensaje("\nResultado");
    }
}