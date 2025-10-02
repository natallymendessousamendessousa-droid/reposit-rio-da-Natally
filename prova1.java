import java.util.Scanner;

public class prova1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double nota1, nota2, nota3, nota4, nota5, nota6, nota7, nota8;

        System.out.print("Nota 1: ");
        nota1 = scanner.nextDouble();

        System.out.print("Nota 2: ");
        nota2 = scanner.nextDouble();

        System.out.print("Nota 3: ");
        nota3 = scanner.nextDouble();

        System.out.print("Nota 4: ");
        nota4 = scanner.nextDouble();

        System.out.print("Nota 5: ");
        nota5 = scanner.nextDouble();

        System.out.print("Nota 6: ");
        nota6 = scanner.nextDouble();

        System.out.print("Nota 7: ");
        nota7 = scanner.nextDouble();

        System.out.print("Nota 8: ");
        nota8 = scanner.nextDouble();

        double bimestre1 = (nota1 + nota2) / 2;
        double bimestre2 = (nota3 + nota4) / 2;
        double bimestre3 = (nota5 + nota6) / 2;
        double bimestre4 = (nota7 + nota8) / 2;

        double semestre1 = (bimestre1 + bimestre2) / 2;
        double semestre2 = (bimestre3 + bimestre4) / 2;

        double mediaFinal = (semestre1 + semestre2) / 2;

        System.out.println("\nPráticas");
        System.out.printf("1º Bimestre: %.1f\n", bimestre1);
        System.out.printf("2º Bimestre: %.1f\n", bimestre2);
        System.out.printf("1º Semestre: %.1f\n", semestre1);
        System.out.println("----------------------");
        System.out.printf("3º Bimestre: %.1f\n", bimestre3);
        System.out.printf("4º Bimestre: %.1f\n", bimestre4);
        System.out.printf("2º Semestre: %.1f\n", semestre2);
        System.out.println("-----------------------");
        System.out.printf("Média Final: %.1f\n", mediaFinal);

    }
}
