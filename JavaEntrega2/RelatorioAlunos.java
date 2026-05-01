import java.util.Scanner;

public class RelatorioAlunos {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int QUANTIDADE_ALUNOS = 5;
        final int QUANTIDADE_NOTAS = 3;

        String[] nomes = new String[QUANTIDADE_ALUNOS];
        double[][] notas = new double[QUANTIDADE_ALUNOS][QUANTIDADE_NOTAS];
        double[] medias = new double[QUANTIDADE_ALUNOS];
        String[] resultados = new String[QUANTIDADE_ALUNOS];

        int aprovados = 0;
        int recuperacao = 0;
        int reprovados = 0;

        double maiorMedia = 0;
        double menorMedia = 100;
        double somaMedias = 0;

        for (int i = 0; i < QUANTIDADE_ALUNOS; i++) {

            scanner.nextLine();

            System.out.print("\nDigite o nome do aluno " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();

            while (nomes[i].trim().length() < 3) {
                System.out.print("Nome inválido. Digite novamente: ");
                nomes[i] = scanner.nextLine();
            }

            double somaNotas = 0;

            for (int j = 0; j < QUANTIDADE_NOTAS; j++) {

                boolean notaValida = false;

                while (!notaValida) {
                    try {
                        System.out.print("Digite a nota " + (j + 1) + " de " + nomes[i] + ": ");
                        notas[i][j] = scanner.nextDouble();

                        while (notas[i][j] < 0 || notas[i][j] > 100) {
                            System.out.print("Nota inválida. Digite novamente a nota " + (j + 1) + ": ");
                            notas[i][j] = scanner.nextDouble();
                        }

                        notaValida = true;

                    } catch (Exception e) {
                        System.out.println("Entrada inválida. Digite apenas números.");
                        scanner.nextLine();
                    }
                }

                somaNotas += notas[i][j];
            }

            medias[i] = somaNotas / QUANTIDADE_NOTAS;
            somaMedias += medias[i];

            resultados[i] = medias[i] >= 70 ? "APROVADO" : medias[i] >= 50 ? "RECUPERAÇÃO" : "REPROVADO";

            switch (resultados[i]) {
                case "APROVADO":
                    aprovados++;
                    break;

                case "RECUPERAÇÃO":
                    recuperacao++;
                    break;

                case "REPROVADO":
                    reprovados++;
                    break;
            }

            maiorMedia = Math.max(maiorMedia, medias[i]);
            menorMedia = Math.min(menorMedia, medias[i]);
        }

        double mediaGeral = somaMedias / QUANTIDADE_ALUNOS;

        System.out.println("\n===== RELATÓRIO INDIVIDUAL =====");

        for (int i = 0; i < QUANTIDADE_ALUNOS; i++) {
            System.out.printf(
                "%s | Notas: %.1f, %.1f, %.1f | Média: %.2f | %s%n",
                nomes[i],
                notas[i][0],
                notas[i][1],
                notas[i][2],
                medias[i],
                resultados[i]
            );
        }

        System.out.println("\n===== ESTATÍSTICAS DA TURMA =====");
        System.out.printf("Maior média: %.2f%n", maiorMedia);
        System.out.printf("Menor média: %.2f%n", menorMedia);
        System.out.printf("Média geral da turma: %.2f%n", mediaGeral);

        System.out.println("\n===== DISTRIBUIÇÃO DE RESULTADOS =====");
        System.out.println("Quantidade de alunos: " + QUANTIDADE_ALUNOS);
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Recuperação: " + recuperacao);
        System.out.println("Reprovados: " + reprovados);

        System.out.println("\n===== MELHOR(ES) ALUNO(S) =====");

        for (int i = 0; i < QUANTIDADE_ALUNOS; i++) {
            System.out.print(medias[i] == maiorMedia ? nomes[i] + " | Média: " + String.format("%.2f", medias[i]) + "\n" : "");
        }

        scanner.close();
    }
}