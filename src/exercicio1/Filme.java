package exercicio1;

public class Filme {
    private String nome;
    private boolean isDublado;

    public Filme(String nome, boolean isDublado) {
        this.nome = nome;
        this.isDublado = isDublado;
    }

    public String getNome() {
        return nome;
    }

    public boolean isDublado() {
        return isDublado;
    }
}
