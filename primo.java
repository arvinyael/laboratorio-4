import java.util.Scanner;
public class primo {

    public static void main(String[] args) {
        Scanner lee = new Scanner(System.in); 
        System.out.print("introduce numero: ");
        int n = lee.nextInt(); 
        if (esPrimo(n)) {
            System.out.println(n + " es un número primo.");
        } else {
            System.out.println(n + " no es un número primo.");
        }
    }

    public static boolean esPrimo(int n) {
        
        if (n <= 1) return false;
        
        if (n <= 3) return true;
        
        if (n % 2 == 0 || n % 3 == 0) return false;

     
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
}
    

