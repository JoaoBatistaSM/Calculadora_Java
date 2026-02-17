public class Calculadora {
    public int somar(int a, int b){
        return a+b;
    }
    public int subtrair(int a, int b){
        return a-b;
    }
    public int multiplicar(int a, int b){
        return a*b;
    }
    public double dividir(double a, double b){
        if(b == 0 ){
            System.out.println("Não é possivel dividir por Zero");
            return 0;
        }
        return a/b;
    }
}

