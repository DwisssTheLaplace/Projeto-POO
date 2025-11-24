import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class disciplinasBanco extends BancoBase {

Scanner teclado = new Scanner(System.in);
private List<disciplinas> disciplinas = new ArrayList<>();

@Override
public void adicionar(Object valor) {
    disciplinas nova = new disciplinas();

    System.out.println("Insira o nome da disciplina (max 50): ");
    nova.setNome(teclado.nextLine());

    System.out.println("Insira a sigla da disciplina (max 5): ");
    nova.setSigla(teclado.nextLine());

    System.out.println("Insira observações (max 500): ");
    nova.setObs(teclado.nextLine());

    disciplinas.add(nova);
    System.out.println("Disciplina " + nova.getNome() + " adicionada com sucesso!");
}

@Override
public void remover(int id) {
    disciplinas removida = null;

    for (disciplinas d : disciplinas) {
        if (d.getId() == id) {
            removida = d;
            break;
        }
    }

    if (removida != null) {
        disciplinas.remove(removida);
        System.out.println("Disciplina " + removida.getNome() + " removida com sucesso!");
    } else {
        System.out.println("Disciplina não encontrada.");
    }
}

// Remover por nome
public void remover(String nome) {
    disciplinas removido = null;
    for (disciplinas d : disciplinas) {
        if (d.getNome().equalsIgnoreCase(nome)) {
            removido = d;
            break;
        }
    }

    if (removido != null) {
        disciplinas.remove(removido);
        System.out.println("Disciplina " + removido.getNome() + " removida com sucesso!");
    } else {
        System.out.println("Disciplina não encontrada.");
    }
}

@Override
public void atualizar(int id) {
    for (disciplinas d : disciplinas) {
        if (d.getId() == id) {
            System.out.println("Disciplina localizada: " + d.getNome());

            System.out.println("Novo nome (Enter para manter):");
            String nome = teclado.nextLine();
            if (!nome.isEmpty()) d.setNome(nome);

            System.out.println("Nova sigla (Enter para manter):");
            String sigla = teclado.nextLine();
            if (!sigla.isEmpty()) d.setSigla(sigla);

            System.out.println("Novas observações (Enter para manter):");
            String obs = teclado.nextLine();
            if (!obs.isEmpty()) d.setObs(obs);

            System.out.println("Disciplina atualizada com sucesso!");
            return;
        }
    }

    System.out.println("Disciplina não encontrada.");
}

@Override
public String pesquisar(int id) {
    for (disciplinas d : disciplinas) {
        if (d.getId() == id) {
            System.out.println("Disciplina encontrada:");
            return d.getAll();
        }
    }

    return "Disciplina não encontrada.";
}

@Override
public int contador() {
    int i = 0;
    for (disciplinas d : disciplinas) {
        i++;
    }
    return i;
}

    @Override
    public void todosRegistros() {
        for (disciplinas d : disciplinas) {
            System.out.println(d.getAll());
        }
    }
}
