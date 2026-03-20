import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int fatorial = 5;      
        int resultado = 1;     
        
        for(int i = fatorial; i >= 1; i--){
            resultado *= i;   
        }
        
        System.out.println("O fatorial de " + fatorial + " é: " + resultado);
    }
}