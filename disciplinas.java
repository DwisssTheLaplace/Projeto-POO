// Classe Base
public class disciplinas extends EntidadeBasev2 {

    private static int proximoId = 1;

    public disciplinas() {
        this.setId(proximoId++);
    }
}
