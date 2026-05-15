import java.util.Scanner;
public class Circulo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double raio, area;
 
        System.out.print("raio do circulo: ");
        raio = ler.nextDouble();
 
        area = Math.PI * raio * raio;
 
        System.out.printf("area do circulo: %.2f\n", area);
    }
}