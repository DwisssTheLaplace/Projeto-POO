import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class cursosBanco extends BancoBase{
    Scanner teclado = new Scanner(System.in);
    private List<cursos> cursos = new ArrayList<>();

    @Override
    public void adicionar(Object curso) {
        cursos novoCurso = new cursos();
        System.out.println("Insira o nome do curso (max 25): ");
        String nome = teclado.nextLine();
        System.out.println("Insira a sigla do curso (max 5): ");
        String sigla = teclado.nextLine();
        System.out.println("Insira a descrição do curso (max 500): ");
        String obs = teclado.nextLine();
        
        novoCurso.setNome(nome);
        novoCurso.setSigla(sigla);
        novoCurso.setObs(obs);
        
        cursos.add(novoCurso);
        System.out.println("Curso " + novoCurso.getNome() + " adicionado com sucesso!");
    }

    @Override
    public void remover(int id) {
        cursos cursoRemovido = null;
        for (cursos c : cursos) {
            if (c.getId() == id) {
                cursoRemovido = c;
                break;
            }
        }

        if (cursoRemovido != null) {
            cursos.remove(cursoRemovido);
            System.out.println("Curso " + cursoRemovido.getNome() + " removido com sucesso!");
        } else {
            System.out.println("Curso não encontrado.");
        }
    }

    //remover por nome
    public void remover(String nome) {
        cursos removido = null;
        for (cursos c : cursos) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                removido = c;
                break;
            }
        }

        if (removido != null) {
            cursos.remove(removido);
            System.out.println("Curso " + removido.getNome() + " removido com sucesso!");
        } else {
            System.out.println("Curso não encontrado.");
        }
    }

    @Override
    public void atualizar(int id) {
        for (cursos c : cursos) {
            if (c.getId() == id) {
                System.out.println("Curso " + c.getNome() + " encontrado!");

                System.out.println("Digite o novo nome (ou deixe vazio para não alterar)");
                String nome = teclado.nextLine();
                if (!nome.isEmpty()) {
                    c.setNome(nome);
                }

                System.out.println("Digite a nova sigla do curso (ou deixe vazio para não alterar)");
                String sigla = teclado.nextLine();
                if (!sigla.isEmpty()) {
                    c.setSigla(sigla);
                }

                System.out.println("Digite a nova descrição do curso (ou deixe vazio para não alterar)");
                String obs = teclado.nextLine();
                if (!obs.isEmpty()) {
                    c.setObs(obs);
                }

                System.out.println("Curso atualizado com sucesso!");
                return;
            }
        }
    }

    @Override
    public String pesquisar(int id) {
        for (cursos c : cursos) {
            if (c.getId() == id) {
                System.out.println("Curso encontrado!");
                return c.getAll();
            }
        }

        System.out.println("Curso não encontrado");
        return null;
    }

    @Override
    public int contador() {
        int i = 0;
        for (cursos c : cursos) {
            i++;
        }
        return i;
    }

    @Override
    public void todosRegistros() {
        for (cursos c : cursos) {
            System.out.println(c.getAll());
        }
    }
}

    

