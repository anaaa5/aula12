public class Retangulo {

    private double altura, largura;

    public Retangulo(){
        this.altura = 1.0;
        this.largura = 1.0;
    }

    public double getAltura (){
        return altura;
    }

    public double getLargura (){
        return largura;
    }

    public void setAltura (double altura){
        if (altura>0.0 && altura<20.0){
            this.altura = altura;
        }else{
            System.out.println("informe um valor entre 0.0 e 20.0");
        }
    }

    public void setLargura (double largura){
        if (largura>0.0 && largura<20.0){
            this.largura = largura;
        }else{
            System.out.println("informe um valor entre 0.0 e 20.0");
        }
    }

    public double perimetro (){
        double perimetro = ((2*altura) + (2*largura));

        return perimetro;
    }

    public double area (){
        double area = (altura*largura);

        return area;
    }
}
