import java.util.Scanner;
public class Caixa {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double comprimento, largura, altura, area;
        System.out.print("comprimento da caixa: ");
        comprimento = ler.nextDouble();
        System.out.print("largura da caixa: ");
        largura = ler.nextDouble();
        System.out.print("altura da caixa: ");
        altura = ler.nextDouble();
        area = 2 * (comprimento * largura + comprimento * altura + largura * altura);
        System.out.printf("area da caixa: %.2f\n", area);
    }
}
 