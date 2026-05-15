import java.util.Scanner;
public class Triangulo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double base, altura, area;
        System.out.print("base do triangulo: ");
        base = ler.nextDouble();
        System.out.print("altura do triangulo: ");
        altura = ler.nextDouble();
        area = (base * altura) / 2;
        System.out.printf("area do triangulo: %.2f\n", area);
    }
}