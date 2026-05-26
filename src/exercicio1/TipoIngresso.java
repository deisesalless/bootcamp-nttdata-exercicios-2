package exercicio1;

import java.math.BigDecimal;

public enum TipoIngresso {
    MEIA_ENTRADA {
        @Override
        public BigDecimal calcularValorIngresso(BigDecimal valorIngresso, int qtdPessoas) {
            return valorIngresso.divide(BigDecimal.TWO);
        }
    },
    FAMILIA {
        @Override
        public BigDecimal calcularValorIngresso(BigDecimal valorIngresso, int qtdPessoas) {
            BigDecimal valorTotal = valorIngresso.multiply(BigDecimal.valueOf(qtdPessoas));
            if (qtdPessoas > 3) return  valorTotal.multiply(BigDecimal.valueOf(0.95));
            else return valorTotal;
        }
    };

    public abstract BigDecimal calcularValorIngresso(BigDecimal valorIngresso, int qtdPessoas);

}
