package Trabalho.main;

import Trabalho.models.*;
import Trabalho.util.DescontoMaiorDoQueJurosException;
import Trabalho.util.InterfaceUsuario;
import Trabalho.models.tipoZona;

import java.io.*;
import java.util.ArrayList;


public class Main {

    public static ArrayList<Financiamento> financiamentos;
    public static void init() {

        try {
            financiamentos = carregarDados();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        if(financiamentos.isEmpty()) {

            try {
                Main.financiamentos.add(
                        new Casa(100000, 20, .15, 60, 150, 0)
                );

                Main.financiamentos.add(
                        new Casa(200000, 35, .4, 120, 300, 0)
                );
            } catch (DescontoMaiorDoQueJurosException ERROR) {
                System.out.println("\n\nERROR: Não foi possível criar o financiamento!\nREASON: " + ERROR.getMessage());
            }

            Main.financiamentos.add(
                    new Apartamento(300000, 30, 0.05, 1, 5)
            );

            Main.financiamentos.add(
                    new Apartamento(400000, 40, 0.05, 2, 12)
            );

            Main.financiamentos.add(
                    new Terreno(15000, 3, .3, tipoZona.Comercial)
            );

        }

    }

    public static InterfaceUsuario UI;

    public static boolean salvarDados() {
        ObjectOutputStream outputStream;

        try {
            outputStream = new ObjectOutputStream(new FileOutputStream("financiamentos.bin"));
            outputStream.writeObject(financiamentos);
            outputStream.flush();
            outputStream.close();
            return true;
        }

        catch (Exception e) {
            e.printStackTrace();
        }

        return false;

    }

    public static ArrayList<Financiamento> carregarDados() throws IOException, ClassNotFoundException {

        ObjectInputStream inputStream;

        var financiamentos = new ArrayList<Financiamento>();

        try {

            File file = new File("financiamentos.bin");

            if(!file.exists() || file.isDirectory()) {
                return financiamentos;
            }

            inputStream = new ObjectInputStream (new FileInputStream("financiamentos.bin"));

            var obj = inputStream.readObject();
            inputStream.close();

            if(obj instanceof ArrayList<?> arrayList){

                for (var financiamento : arrayList) {
                    if(financiamento instanceof Financiamento) {
                        financiamentos.add((Financiamento) financiamento);
                    }
                }

                return financiamentos;

            }

        } catch (ClassNotFoundException | IOException e) {
            System.out.println("ERROR: Não foi possível carregar a lista de financiamentos!");
            throw e;
        }

        return financiamentos;

    }

    public static void main(String[] args) {

        init();

        UI = new InterfaceUsuario();

        while(true) {

            if(UI.tick() == -1)
                break;

        }

    }
}
