// Classe Base
public class cursos extends EntidadeBasev2 {

    private static int proximoId = 1;

    public cursos() {
        this.setId(proximoId++);
    }
}

