import java.util.Scanner;
public class Tubo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double raio, altura, areaBase, areaLateral, areaTotal;
        System.out.print("raio do tubo: ");
        raio = ler.nextDouble();
        System.out.print("altura do tubo: ");
        altura = ler.nextDouble();
        areaBase = Math.PI * raio * raio;
        areaLateral = 2 * Math.PI * raio * altura;
        areaTotal = 2 * areaBase + areaLateral;
        System.out.printf("area das bases: %.2f\n", 2 * areaBase);
        System.out.printf("area lateral: %.2f\n", areaLateral);
        System.out.printf("area total do tubo: %.2f\n", areaTotal);
    }
}