import exceptions.CalculadoraException;

public class App {
    public static void main(String[] args) {

        int n1 = 5;
        int n2 = 2;
        int resultado;
        Calculadora calculadora = new Calculadora();
        try{
            resultado= calculadora.dividir(n1,n2);
            System.out.println(resultado);

        } catch (CalculadoraException e) {
            e.printStackTrace();
        }finally {
            System.out.println("Hemos finalizado el calculo exitoso o no!!!");
        }

    }
}
