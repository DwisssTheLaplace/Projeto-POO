// Classe abstrata e pai
public abstract class EntidadeBase {
    private int id;
    private String nome;
    private String sigla;

    // Metodos Set e Get
    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public void setNome(String nome) {
        if (nome.length() > 50) {
            System.out.println("Erro - Nome não pode ter mais que 50 caracteres");
            return;
        }
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public void setSigla(String sigla) {
        if (sigla.length() > 5) {
            System.out.println("Erro - Sigla não pode ter mais que 5 caracteres");
        } 
        this.sigla = sigla;
    }

    public String getSigla() {
        return this.sigla;
    }

    public String getAll() {
        return this.getId() + " - " + this.getNome() + " - " + this.getSigla();
    }
}
