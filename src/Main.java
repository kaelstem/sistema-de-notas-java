import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String[] nomes = new String[50];
        double[][] notas = new double[50][3];

        int quantidade = 0;
        int opcao;

        do {

            System.out.println("\n===== SISTEMA ESCOLAR =====");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Registrar notas");
            System.out.println("3 - Calcular media");
            System.out.println("4 - Consultar boletim");
            System.out.println("5 - Listar alunos");
            System.out.println("6 - Sair");

            System.out.print("Escolha uma opcao: ");
            opcao = entrada.nextInt();

            switch (opcao) {

                case 1:

                    if (quantidade < 50) {

                        entrada.nextLine();

                        System.out.print("Nome do aluno: ");
                        nomes[quantidade] = entrada.nextLine();

                        quantidade++;

                        System.out.println("Aluno cadastrado!");

                    } else {
                        System.out.println("Limite de alunos atingido!");
                    }

                    break;

                case 2:

                    System.out.print("Numero do aluno (1 a " + quantidade + "): ");
                    int alunoNota = entrada.nextInt() - 1;

                    if (alunoNota >= 0 && alunoNota < quantidade) {

                        for (int i = 0; i < 3; i++) {

                            do {
                                System.out.print("Digite a nota " + (i + 1) + ": ");
                                notas[alunoNota][i] = entrada.nextDouble();

                                if (notas[alunoNota][i] < 0 || notas[alunoNota][i] > 10) {
                                    System.out.println("Nota invalida! Digite entre 0 e 10.");
                                }

                            } while (notas[alunoNota][i] < 0 || notas[alunoNota][i] > 10);
                        }

                        System.out.println("Notas registradas!");

                    } else {
                        System.out.println("Aluno nao encontrado!");
                    }

                    break;

                case 3:

                    System.out.print("Numero do aluno: ");
                    int alunoMedia = entrada.nextInt() - 1;

                    if (alunoMedia >= 0 && alunoMedia < quantidade) {

                        double media = (notas[alunoMedia][0] +
                                notas[alunoMedia][1] +
                                notas[alunoMedia][2]) / 3;

                        System.out.printf("Media: %.2f%n", media);

                        if (media >= 6) {
                            System.out.println("Situacao: APROVADO");
                        } else {
                            System.out.println("Situacao: REPROVADO");
                        }

                    } else {
                        System.out.println("Aluno nao encontrado!");
                    }

                    break;

                case 4:

                    System.out.print("Numero do aluno: ");
                    int alunoBoletim = entrada.nextInt() - 1;

                    if (alunoBoletim >= 0 && alunoBoletim < quantidade) {

                        double media = (notas[alunoBoletim][0] +
                                notas[alunoBoletim][1] +
                                notas[alunoBoletim][2]) / 3;

                        System.out.println("\n===== BOLETIM =====");
                        System.out.println("Aluno: " + nomes[alunoBoletim]);
                        System.out.println("Nota 1: " + notas[alunoBoletim][0]);
                        System.out.println("Nota 2: " + notas[alunoBoletim][1]);
                        System.out.println("Nota 3: " + notas[alunoBoletim][2]);
                        System.out.printf("Media: %.2f%n", media);

                        if (media >= 6) {
                            System.out.println("Situacao: APROVADO");
                        } else {
                            System.out.println("Situacao: REPROVADO");
                        }

                    } else {
                        System.out.println("Aluno nao encontrado!");
                    }

                    break;

                case 5:

                    if (quantidade == 0) {
                        System.out.println("Nenhum aluno cadastrado!");
                    } else {

                        System.out.println("\n===== ALUNOS CADASTRADOS =====");

                        for (int i = 0; i < quantidade; i++) {
                            System.out.println((i + 1) + " - " + nomes[i]);
                        }
                    }

                    break;

                case 6:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 6);

        entrada.close();
    }
}