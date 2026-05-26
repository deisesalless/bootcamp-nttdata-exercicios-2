import exercicio1.Filme;
import exercicio1.Ingresso;
import exercicio1.TipoIngresso;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Ingresso ingressoFamilia = new Ingresso(BigDecimal.valueOf(10.0), TipoIngresso.FAMILIA, new Filme("Tarzã", true), 6);
        System.out.println("Valor real do ingresso unidade: " + ingressoFamilia.getValorInteiro());
        System.out.println("Valor familia do ingresso: " + ingressoFamilia.getValorIngresso());

        Ingresso ingressoMeia = new Ingresso(BigDecimal.valueOf(10.0), TipoIngresso.MEIA_ENTRADA, new Filme("Tarzã", false));
        System.out.println("Valor real do ingresso unidade: " + ingressoMeia.getValorInteiro());
        System.out.println("Valor meia do ingresso: " + ingressoMeia.getValorIngresso());
    }
}