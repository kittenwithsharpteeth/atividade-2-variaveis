import java.util.Scanner;
public class Retangulo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double base, altura, area;
        System.out.print("base do retangulo: ");
        base = ler.nextDouble();
        System.out.print("altura do retangulo: ");
        altura = ler.nextDouble();
        area = base * altura;
        System.out.printf("area do retangulo: %.2f\n", area);
    }
}