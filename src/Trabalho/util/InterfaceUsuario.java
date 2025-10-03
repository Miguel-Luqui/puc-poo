package Trabalho.util;

import Trabalho.main.Main;
import Trabalho.models.*;
import java.io.FileWriter;
import java.util.Scanner;

import static Trabalho.main.Main.salvarDados;

public class InterfaceUsuario {

    Scanner scanner = new Scanner(System.in);

    Financiamento _financiamento;

    double totalImoveis = 0;
    double totalFinanciamentos = 0;

    private double filterInput(String mensagem, String mensagem2, double maximum, double minimum) {

        double output;

        System.out.printf(mensagem);

        while(scanner.hasNext()) {

            double input;

            if(scanner.hasNextDouble()) {

                if((input = scanner.nextDouble()) < minimum || input > maximum) {

                    System.out.println("\nERROR: O valor digitado está fora do intervalo permitido! Tente novamente.");
                    System.out.printf(mensagem);
                    continue;

                }

                output = input;

                System.out.printf(mensagem2, output);
                return output;
            }

            System.out.println("\nERROR: O valor digitado é inválido! Tente novamente.");
            System.out.println("Digite uma opção válida: ");

            scanner.next();

        }

        throw new RuntimeException("ERROR: Eu sou um EasterEgg.");

    }

    private double menuNovoFinanciamento() {

        System.out.println(
                """

                        ===> Novo Financiamento <===

                        (1) Casa
                        (2) Apartamento
                        (3) Terreno
                        
                        (0) Retornar ao menu principal
                        """
        );

        int userInput = (int)filterInput("Digite uma opção válida: ",
                "Você selecionou a opção: %.0f\n", 3, 0);

        if(userInput == 0) return -1;

        double valorImovel = filterInput("\nDigite o valor do imóvel: ",
                "Você definiu o valor do imóvel como R$%.2f\n", 5000000000d, 0);

        int prazoFinanciamento = (int)filterInput("\nDigite o prazo do financiamento (anos): ",
                "Você definiu o prazo do financiamento como %.0f ano(s).\n", 50, 1);

        double taxaJurosAnual = filterInput("\nDigite a taxa do juros anual do financiamento em porcentagem(%%): ",
                "Você definiu a taxa do juros anual como %.2f%%\n", 100, 0) / 100;

        switch(userInput) {

            case 1:

                double tamanhoCasa = filterInput("\nDigite o tamanho da area construída da casa em m²: ",
                        "Você definiu o tamanho da area construída como %.1fm²\n", 40000, 1);

                double areaTerreno = filterInput("\nDigite o tamanho do terreno em m²: ",
                        "Você definiu o tamanho do terreno como %.1fm²\n", 40000, 1);

                double desconto = filterInput("\nDigite a taxa do desconto anual do financiamento em porcentagem(%%): ",
                        "Você definiu a taxa do desconto anual como %.0f%%\n", 100, 0) / 100;

                try {
                    _financiamento = new Casa(valorImovel, prazoFinanciamento, taxaJurosAnual, tamanhoCasa, areaTerreno, desconto);
                }

                catch(DescontoMaiorDoQueJurosException ERROR) {
                    System.out.println("\n\nERROR: Não foi possível criar o financiamento!\nREASON: " + ERROR.getMessage());
                }

                break;

            case 2:

                double tamanhoGaragem = filterInput("\nDigite o quantidade de vagas da garagem: ",
                        "Você definiu a quantidade de vagas como %.0f\n", 400, 0);

                double andarPredio = filterInput("\nDigite o número do andar do apartamento: ",
                        "Você definiu o andar do apartamento como %.0f\n", 200, 0);

                _financiamento = new Apartamento(valorImovel, prazoFinanciamento, taxaJurosAnual, tamanhoGaragem, andarPredio);

                break;

            case 3:

                System.out.println(
                        """
        
                                ===> Tipo da Zona <===
        
                                (1) Comercial
                                (2) Residencial
                                """
                );

                int tipoIndex = (int)filterInput("Digite o tipo da zona do terreno: ",
                        "Você selecionou a opção: %.0f\n", 2, 1);

                var tipo = tipoZona.values()[tipoIndex];

                _financiamento = new Terreno(valorImovel, prazoFinanciamento, taxaJurosAnual, tipo);

                break;

        }


        if(_financiamento != null) {
            totalImoveis += _financiamento.ValorImovel();
            totalFinanciamentos += _financiamento.pagamentoTotal();

            System.out.println("\n\nNovo Financiamento: ");

            _financiamento.imprimirDados();

            Main.financiamentos.add(_financiamento);
        }

        int i = 1;

        for (var f : Main.financiamentos) {

            try {
                FileWriter writer = new FileWriter("financiamento" + i + ".txt");

                writer.write(f.toString());

                writer.close();
            }

            catch (java.io.IOException IOException) {
                IOException.printStackTrace();
            }

            i++;
        }

        salvarDados();

        if(salvarDados()) {
            System.out.println("\nSalvo com sucesso.\n");

            System.out.printf("Valor total de todos os imóveis:\n%.2f\n", totalImoveis);

            System.out.printf("\nValor total de todos os financiamentos:\n%.2f\n", totalFinanciamentos);
        }

        else {
            System.out.println("\nERROR: Falha ao salvar os dados!\n");
        }

        return -1;

    }

    private double menuPrincipal() {

        while(true) {
            System.out.println(
                    """
                                
                            ===> Menu principal <===
                                
                            (1) Listar financiamentos
                            (2) Criar novo financiamento
                                                        
                            (0) Encerrar o programa
                            """
            );

            int userInputMenu = (int) filterInput("Digite uma opção válida: ",
                    "Você selecionou a opção: %.0f\n", 2, 0);

            if (userInputMenu == 0) {break;}

            switch (userInputMenu) {

                case 1:

                    Trabalho.models.Financiamento[] Lista = Main.financiamentos.toArray(new Financiamento[0]);

                    for (int i=0; i<Lista.length; i=i+1) {

                        System.out.printf("Finaciamento %d:\n", i+1);
                        Lista[i].imprimirDados();

                        totalImoveis += Lista[i].ValorImovel();
                        totalFinanciamentos += Lista[i].pagamentoTotal();

                    }

                    System.out.printf("\nValor total de todos os imóveis:\n%.2f\n", totalImoveis);

                    System.out.printf("\nValor total de todos os financiamentos:\n%.2f\n", totalFinanciamentos);

                    break;

                case 2:
                    if(menuNovoFinanciamento() == -1) {
                        System.out.println("\nVocê retornou ao menu principal.");
                    }
                    break;
            }

        }

        return -1;

    }

    public int tick() {

        while (true) {if (menuPrincipal() == -1) {System.exit(0);}}

    }

}
