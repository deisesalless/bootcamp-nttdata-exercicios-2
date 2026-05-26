package exercicio1;

import java.math.BigDecimal;

public class Ingresso {
    private BigDecimal valorInteiro;
    private BigDecimal valorIngresso;
    private TipoIngresso tipo;
    private Filme filme;
    private int qtdPessoas;

    // construtor para meia entrada
    public Ingresso(BigDecimal valorInteiro, TipoIngresso tipo, Filme filme) {
        this.valorInteiro = valorInteiro;
        this.tipo = tipo;
        this.filme = filme;
        this.valorIngresso = BigDecimal.ZERO;
    }

    // construtor para ingresso família
    public Ingresso(BigDecimal valorInteiro, TipoIngresso tipo, Filme filme, int qtdPessoas) {
        this.valorInteiro = valorInteiro;
        this.valorIngresso = BigDecimal.ZERO;
        this.tipo = tipo;
        this.filme = filme;
        this.qtdPessoas = qtdPessoas;
    }

    public BigDecimal getValorInteiro() {
        return valorInteiro;
    }

    public void setValorInteiro(BigDecimal valorInteiro) {
        this.valorInteiro = valorInteiro;
    }

    public BigDecimal getValorIngresso() {
        if (tipo.equals(TipoIngresso.MEIA_ENTRADA)) {
            return TipoIngresso.MEIA_ENTRADA.calcularValorIngresso(getValorInteiro(), 1);
        } else {
            return TipoIngresso.FAMILIA.calcularValorIngresso(getValorInteiro(), qtdPessoas);
        }
    }

    public void setValorIngresso(BigDecimal valorIngresso) {
        this.valorIngresso = valorIngresso;
    }

    public TipoIngresso getTipo() {
        return tipo;
    }

    public void setTipo(TipoIngresso tipo) {
        this.tipo = tipo;
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public int getQtdPessoas() {
        return qtdPessoas;
    }

    public void setQtdPessoas(int qtdPessoas) {
        this.qtdPessoas = qtdPessoas;
    }
}
