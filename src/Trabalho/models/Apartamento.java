package Trabalho.models;

public class Apartamento extends Financiamento{

    public Apartamento(double valorImovel, int prazoFinanciamento, double taxaJurosAnual, double vagasGaragem, double numeroAndar) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        _vagasGaragem = vagasGaragem;
        _numeroAndar = numeroAndar;
    }

    private final double taxaMensal = (TaxaJurosAnual() / 12);

    private final double meses = (PrazoFinanciamento() * 12);

    private final double _vagasGaragem;

    private final double _numeroAndar;

    @Override
    public double pagamentoMensal() {

        double pm;
        pm = (ValorImovel() * taxaMensal) / (1 - Math.pow(1 + taxaMensal, -meses));
        return pm;

    }

    @Override
    public double pagamentoTotal(){
        double pt;
        pt = pagamentoMensal() * meses;
        return pt;
    }

    @Override
    public void imprimirDados() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        var stringBuilder = new StringBuilder();

        stringBuilder.append(String.format("Valor do Imóvel = R$%.2f", ValorImovel()));

        stringBuilder.append(String.format("\nPagamento Mensal = R$%.2f", pagamentoMensal()));

        stringBuilder.append(String.format("\nPagamento Total = R$%.2f", pagamentoTotal()));

        stringBuilder.append(String.format("\nVagas de Garagem: = %.0f", _vagasGaragem));

        if(_numeroAndar == 0) {
            stringBuilder.append("\nNúmero do Andar = Térreo");
        }

        else {
            stringBuilder.append(String.format("\nNúmero do Andar = %.0f\n", _numeroAndar));
        }

        return stringBuilder.toString();

    }
    
}
