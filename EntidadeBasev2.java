// Classe filha, abstrata e pai
public abstract class EntidadeBasev2 extends EntidadeBase{
    private String obs;
    
    // Métodos set e get
    public void setObs(String obs) {
        if (obs.length() > 500) {
            System.out.println("Erro - Observação não pode ter mais que 500 caracteres");
            return;
        }
        this.obs = obs;
    }

    public String getObs() {
        return this.obs;
    }

    @Override
    public String getAll() {
        return this.getId() + " - " + this.getNome() + " - " + this.getSigla() + " - " + this.getObs();
    }
}
