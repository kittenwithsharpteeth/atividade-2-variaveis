import java.util.Scanner;
public class Bola {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double raio, area;
        System.out.print("raio da bola: ");
        raio = ler.nextDouble();
        area = 4 * Math.PI * raio * raio;
        System.out.printf("area da bola: %.2f\n", area);
    }
}