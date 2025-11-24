// Modelo base para bancos
public abstract class BancoBase {  
    // Funções obrigatórias (abstract)

    public abstract void adicionar(Object valor);
    public abstract void remover(int codigo);
    public abstract void atualizar(int codigo);
    public abstract String pesquisar(int codigo);
    public abstract int contador();
    public abstract void todosRegistros();
}
