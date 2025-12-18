
import java.util.Scanner;

public class TesteRetangulo {
    public static void main (String[] args){
        Retangulo retangulo = new Retangulo();
        Scanner scanner = new Scanner (System.in);
        
        System.out.println("informe a altura do novo retângulo: ");
        double altura = scanner.nextDouble();
        retangulo.setAltura(altura);

        System.out.println("informe a largura do novo retângulo: ");
        double largura = scanner.nextDouble();
        retangulo.setLargura(largura);

        double area = retangulo.area();
        System.out.printf("área do retângulo: %.2f\n", area);

        double perimetro = retangulo.perimetro();
        System.out.printf("perímetro do retângulo: %.2f\n", perimetro);
    }
}
