import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double[] notas = new double[8];
        double soma1Semestre = 0, soma2Semestre = 0;

        System.out.println("=== SISTEMA ESCOLAR ===");
        System.out.println("Informe as 8 notas anuais (0 a 10):");

        // Leitura das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota do " + (i + 1) + "º bimestre: ");
            notas[i] = entrada.nextDouble();

            // Soma conforme o semestre
            if (i < 4)
                soma1Semestre += notas[i];
            else
                soma2Semestre += notas[i];
        }

        // Cálculos das médias
        double media1Semestre = soma1Semestre / 4;
        double media2Semestre = soma2Semestre / 4;
        double mediaFinal = (media1Semestre + media2Semestre) / 2;

        // Exibição dos resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Notas bimestrais:");
        for (int i = 0; i < 8; i++) {
            System.out.printf("Bimestre %d: %.2f%n", (i + 1), notas[i]);
        }

        System.out.printf("%nMédia do 1º semestre: %.2f%n", media1Semestre);
        System.out.printf("Média do 2º semestre: %.2f%n", media2Semestre);
        System.out.printf("MÉDIA FINAL: %.2f%n", mediaFinal);

        // Situação opcional
        if (mediaFinal >= 6)
            System.out.println("Situação: APROVADO ✅");
        else
            System.out.println("Situação: REPROVADO ❌");

        entrada.close();
    }
}
