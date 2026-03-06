import java.util.Scanner;

public class atividade{
    public static double peri(double a) {
        return a*4;
    }

    public static double areacirc(double a) {
        return 3.14*(a*a);
    }

    public static double centimetros(double a) {
        return a*100000;
    }

    public static double energia(double a, double b) {
        double kwh = (a*b)/1000;
        return kwh;
    }

    public static double velocidade(double a,double b) {
        double vm = a/b;
        return vm;
    }

    public static double acrescimo(double a) {
        double acrescimo = a * 0.15;
        double valoracrescido = a + acrescimo;
        return valoracrescido;
    }

    public static double MILILITROS(double a) {
        double ml = a*1000;
        return ml;
    }

    public static double trapezio(double a, double b, double c) {
        double area = (a+b)*c/2;
        return area;
    }

    public static double minutos(double a) {
        double min = a/60;
        return min;
    }

    public static double estudo(double a) {
        double minestudos = a*60;
        return minestudos;
    }
    public static void main (String[] args){
        Scanner leitor = new Scanner(System.in);
        while(true){
            System.out.println("Escolha uma operação(use de 1 a 10):");
            int num = leitor.nextInt();
            System.out.println();
            System.out.println("==========================================");
            System.out.println();
            System.out.println("1 perimetro\n\n2 area do circulo\n\n3 km para centimetros\n\n4 watts para km/h\n\n5 velocidade media\n\n6 acréscimo de 15%\n\n7 litros para mililitros\n\n8 trapezio\n\n9 segundos para minutos\n\n10 horas de estudo para minutos");
            System.out.println();
            System.out.println("==========================================");

            switch (num) {
                case 1:
                    System.out.println("Calcular perimetro do quadrado!");
                    System.out.println();

                    System.out.println("Escolha um valor");
                    double valor = leitor.nextDouble();

                    double perimetro = valor*4;

                    System.out.println(perimetro);
                    break;
                case 2:
                    System.out.println("Calcular a area do circulo!");
                    System.out.println();

                    System.out.println("Defina o valor do raio: ");
                    double raio = leitor.nextDouble();

                    double areacirc = 3.14*raio*raio;
            
                    System.out.println(areacirc);
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Converter km para cm!");
                    System.out.println();
            
                    System.out.println("Defina o valor do km: ");
                    double km = leitor.nextDouble();

                    double centimetros = km * 100000;

                    System.out.println(centimetros);
                    break;
                case 4:
                    System.out.println("Converter watts para kwh!");
                    System.out.println();
            
                    System.out.println("Defina o valor de watt: ");
                    double watts = leitor.nextDouble();
                    System.out.println("Defina quantas horas de uso: ");
                    int horas = leitor.nextInt();

                    double kilowh = (watts*horas)/1000;
            
                    System.out.println(kilowh);
                    break;
                case 5:
                    System.out.println("Calcular velocidade media!");
                    System.out.println();
            
                    System.out.println("Defina o valor da distancia em km: ");
                    double distancia = leitor.nextDouble();
                    System.out.println("Defina o tempo passado: ");
                    double tempo = leitor.nextDouble();

                    double vm = distancia/tempo;

                    System.out.println(vm);
                    break;
                case 6:
                    System.out.println("Calcular acrescimo!");
                    System.out.println();
            
                    System.out.println("Defina o valor: ");
                    double preço = leitor.nextDouble();

                    double acrescimo = preço * 0.15;

                    double preçoacrecido = preço + acrescimo;

                    System.out.println(preçoacrecido);
                    break;
                case 7:
                    System.out.println("Coverter de litros de leite para litros!");
                    System.out.println();

                    System.out.println("Defina quantos litros: ");
                    double liter = leitor.nextDouble();

                    double ml = liter * 1000;

                    System.out.println(ml);
                    break;
                case 8:
                    System.out.println("Calcular area do trapezio!");
                    System.out.println();

                    System.out.println("Defina o valor da base maior: ");
                    double bsmaior = leitor.nextDouble();
                    System.out.println("Defina o valor da base menor: ");
                    double bsmenor = leitor.nextDouble();
                    System.out.println("Defina o valor da altura: ");
                    double h = leitor.nextDouble();

                    double areatrapezio = (bsmaior+bsmenor)*h/2;

                    System.out.println(areatrapezio);
                    break;
                case 9:
                    System.out.println("Converter de segundos para minutos!");
                    System.out.println();

                    System.out.println("Defina quantos segundos: ");
                    double sec = leitor.nextDouble();

                    double min = sec/60;

                    System.out.println(min);
                    break;
                case 10:
                    System.out.println("Calcular total de minutos estudados!");
                    System.out.println();

                    System.out.println("Defina quantas horas de estudo: ");
                    double tempestudo = leitor.nextDouble();

                    double horasestudo = tempestudo*60;

                    System.out.println(horasestudo);
                default:
                    break;
            }
        }
    }
}