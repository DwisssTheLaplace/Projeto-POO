import java.util.Scanner;

public class CRUDprincipal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcao;

        // instâncias dos bancos
        cursosBanco cursos = new cursosBanco();
        disciplinasBanco disciplinas = new disciplinasBanco();
        periodosBanco periodos = new periodosBanco();

        do {
            System.out.println("_--          MENU PRINCIPAL          --__");
            System.out.println(".. 1. CRUD de Cursos                   ..");
            System.out.println(".. 2. CRUD de Disciplinas              ..");
            System.out.println(".. 3. CRUD de Periodos                 ..");
            System.out.println(".. 9. Sair                             ..");
            System.out.print("Escolha uma opção: ");
            opcao = teclado.nextInt();
            teclado.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    CRUDcursos.menu(cursos);
                    break;
                case 2:
                    CRUDdisciplinas.menu(disciplinas);
                    break;
                case 3:
                    CRUDperiodo.menu(periodos);
                    break;
                case 9:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

            System.out.println();

        } while (opcao != 9);

        teclado.close();
    }
}
