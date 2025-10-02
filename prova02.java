import java.util.Scanner;

public class prova02 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        System.out.print("\n--- Conversão de Temperatura ---");
        System.out.print("\nTemperatura em Celsius: " + celsius);
        System.out.print("\nTemperatura em Fahrenheit: "+ fahrenheit);
        System.out.print("\nTemperatura em Kelvin: " + kelvin);


    }
}
