package Trabalho.models;

public class Terreno extends Financiamento{

    public Terreno(double valorImovel, int prazoFinanciamento, double taxaJurosAnual, tipoZona tipoZona) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        _tipoZona = tipoZona;
    }

    private final tipoZona _tipoZona;

    @Override
    public double pagamentoMensal() {

        double pm;
        pm = (ValorImovel() / (PrazoFinanciamento() * 12)) * (1 + (TaxaJurosAnual() / 12));
        return pm * 1.02;

    }

    @Override
    public double pagamentoTotal() {
        return pagamentoMensal() * (PrazoFinanciamento() * 12);
    }

    @Override
    public void imprimirDados() {
        System.out.println(this);
    }

    @Override
    public String toString() {

        return String.format("Valor do Imóvel = R$%.2f", ValorImovel()) +
                String.format("\nPagamento Mensal = R$%.2f", pagamentoMensal()) +
                String.format("\nPagamento Total = R$%.2f", pagamentoTotal()) +
                String.format("\nTipo da Zona = " + _tipoZona + "\n");
        
    }

}
