import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class periodosBanco extends BancoBase {

Scanner teclado = new Scanner(System.in);
private List<periodos> periodos = new ArrayList<>();

@Override
public void adicionar(Object valor) {
    periodos novo = new periodos();

    System.out.println("Insira o nome do período (max 50): ");
    novo.setNome(teclado.nextLine());

    System.out.println("Insira a sigla do período (max 5): ");
    novo.setSigla(teclado.nextLine());

    periodos.add(novo);
    System.out.println("Período " + novo.getNome() + " adicionado com sucesso!");
}

@Override
public void remover(int id) {
    periodos removido = null;

    for (periodos p : periodos) {
        if (p.getId() == id) {
            removido = p;
            break;
        }
    }

    if (removido != null) {
        periodos.remove(removido);
        System.out.println("Período " + removido.getNome() + " removido com sucesso!");
    } else {
        System.out.println("Período não encontrado.");
    }
}

// Remover por nome
public void remover(String nome) {
    periodos removido = null;
    for (periodos p : periodos) {
        if (p.getNome().equalsIgnoreCase(nome)) {
            removido = p;
            break;
        }
    }

    if (removido != null) {
        periodos.remove(removido);
        System.out.println("Período " + removido.getNome() + " removido com sucesso!");
    } else {
        System.out.println("Período não encontrado.");
    }
}


@Override
public void atualizar(int id) {
    for (periodos p : periodos) {
        if (p.getId() == id) {
            System.out.println("Período localizado: " + p.getNome());

            System.out.println("Novo nome (Enter para manter):");
            String nome = teclado.nextLine();
            if (!nome.isEmpty()) p.setNome(nome);

            System.out.println("Nova sigla (Enter para manter):");
            String sigla = teclado.nextLine();
            if (!sigla.isEmpty()) p.setSigla(sigla);

            System.out.println("Período atualizado com sucesso!");
            return;
        }
    }

    System.out.println("Período não encontrado.");
}

@Override
public String pesquisar(int id) {
    for (periodos p : periodos) {
        if (p.getId() == id) {
            System.out.println("Período encontrado:");
            return p.getAll();
        }
    }

    return "Período não encontrado.";
}

@Override
public int contador() {
    int i = 0;
    for (periodos p : periodos) {
        i++;
    }
    return i;
}

    @Override
    public void todosRegistros() {
        for (periodos p : periodos) {
            System.out.println(p.getAll());
        }
    }
}
