import java.util.Scanner;
public class Piramide {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double base, alturaTriangulo, areaBase, areaLateral, areaTotal;
 
        System.out.print("lado da base da piramide: ");
        base = ler.nextDouble();
 
        System.out.print("altura do triangulo lateral: ");
        alturaTriangulo = ler.nextDouble();
 
        areaBase = base * base;
        areaLateral = 4 * ((base * alturaTriangulo) / 2);
        areaTotal = areaBase + areaLateral;
 
        System.out.printf("area da base: %.2f\n", areaBase);
        System.out.printf("area lateral: %.2f\n", areaLateral);
        System.out.printf("area total da piramide: %.2f\n", areaTotal);
    }
}