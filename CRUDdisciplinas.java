import java.util.Scanner;

public class CRUDdisciplinas {
    public static void menu(disciplinasBanco banco) {
        Scanner teclado = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("_--        CRUD DE DISCIPLINAS       --__");
            System.out.println("..      1.      Adicionar              ..");
            System.out.println("..      2.    Remover por ID           ..");
            System.out.println("..      3.   Remover por Nome          ..");
            System.out.println("..      4.      Atualizar              ..");
            System.out.println("..      5.   Pesquisar por ID          ..");
            System.out.println(".. 6.  Quantidade de Disciplinas       ..");
            System.out.println(".. 7.    Todas as Disciplinas          ..");
            System.out.println("..      9.       Voltar                ..");
            System.out.print("Escolha uma opção: ");
            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {
                case 1:
                    banco.adicionar(null);
                    break;
                case 2:
                    System.out.print("Digite o ID da disciplina a remover: ");
                    int idRemover = teclado.nextInt();
                    teclado.nextLine();
                    banco.remover(idRemover);
                    break;
                case 3:
                    System.out.print("Digite o nome da disciplina a remover: ");
                    String nomeRemover = teclado.nextLine();
                    banco.remover(nomeRemover);
                    break;
                case 4:
                    System.out.print("Digite o ID da disciplina a atualizar: ");
                    int idAtualizar = teclado.nextInt();
                    teclado.nextLine();
                    banco.atualizar(idAtualizar);
                    break;
                case 5:
                    System.out.print("Digite o ID da disciplina a pesquisar: ");
                    int idPesquisar = teclado.nextInt();
                    teclado.nextLine();
                    String resultado = banco.pesquisar(idPesquisar);
                    System.out.println(resultado);
                    break;
                case 6:
                    System.out.println("Quantidade de disciplinas: " + banco.contador());
                    break;
                case 7:
                    banco.todosRegistros();
                    break;
                case 9:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 9);
    }
}
