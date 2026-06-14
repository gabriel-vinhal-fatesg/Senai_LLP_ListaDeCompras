package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<listaCompras> repositorioListas = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            System.out.print(">> Opção: ");
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1 -> novaLista();
                case 2 -> fazerCompras();
                case 3 -> relatorio();
                case 0 -> System.out.println("Saindo do sistema");
                default -> System.out.println("Opção inválida, tente novamente\n");
            }
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println(".-------------------.");
        System.out.println("| Gestão de compras |");
        System.out.println("'-------------------'");
        System.out.println("Selecione a opcao:");
        System.out.println("1. Nova lista");
        System.out.println("2. Fazer compras");
        System.out.println("3. Relatorio");
        System.out.println("0. Sair");
        System.out.println();
    }

    private static void novaLista() {
        String dataSugerida = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String nomePadrao = "lista_" + dataSugerida;

        System.out.print(">> Nova lista, informe o nome [" + nomePadrao + "]: ");
        String nomeInput = scanner.nextLine().trim();
        String nomeLista = nomeInput.isEmpty() ? nomePadrao : nomeInput;

        listaCompras novaLista = new listaCompras(nomeLista);

        while (true) {
            System.out.println(">> ---Informe o item-------");
            System.out.print(">> Descrição: ");
            String descricao = scanner.nextLine().trim();
            if (descricao.isEmpty()) {
                System.out.println(">> ---Lista salva!-------");
                break;
            }

            System.out.print("   Unidade (UN, KG, LT, CX): ");
            String unidade = scanner.nextLine().toUpperCase().trim();

            System.out.print("   Quantidade: ");
            int quantidade = Integer.parseInt(scanner.nextLine());

            novaLista.adicionarItem(new itemCompra(descricao, unidade, quantidade));
        }
        repositorioListas.add(novaLista);
        System.out.println();
    }

    private static void fazerCompras() {
        listaCompras lista = selecionarLista();
        if (lista == null) return;

        System.out.println("   ---Fazer compras [" + lista.getNome() + "]---");
        int totalItens = lista.getItens().size();

        for (int i = 0; i < totalItens; i++) {
            itemCompra item = lista.getItens().get(i);
            System.out.printf("   (%d/%d) Produto %s %d %s\n", (i + 1), totalItens, item.getDescricao(), item.getQuantidadePlanejada(), item.getUnidade());

            System.out.print("  Quantidade [" + item.getQuantidadePlanejada() + " " + item.getUnidade() + "]: ");
            String qtdInput = scanner.nextLine().trim();
            int quantidadeFinal = qtdInput.isEmpty() ? item.getQuantidadePlanejada() : Integer.parseInt(qtdInput);

            System.out.print("   Preço: ");
            double preco = Double.parseDouble(scanner.nextLine());

            if (preco == 0) {
                continue;
            }

            item.setQuantidadeComprada(quantidadeFinal);
            item.setPrecoUnitario(preco);
            System.out.printf("   Total do item: R$ %.2f\n", item.getTotalItem());
        }

        System.out.println("   ---Total------------------");
        System.out.printf("   R$: %.2f\n\n", lista.calcularTotalLista());
    }

    private static void relatorio() {
        listaCompras lista = selecionarLista();
        if (lista == null) return;

        System.out.println("      Relatório [" + lista.getNome() + "]   ");
        System.out.println("   Item, Descrição, Qtd, UN, Preço");

        int contador = 1;
        for (itemCompra item : lista.getItens()) {
            if (item.getPrecoUnitario() > 0) {
                System.out.printf("   %d, %s, %d, %s, %.2f\n",
                        contador++,
                        item.getDescricao(),
                        item.getQuantidadeComprada(),
                        item.getUnidade(),
                        item.getPrecoUnitario());
            }
        }
        System.out.printf("   0, TOTAL, %d, UN, %.2f\n\n", lista.getQuantidadeTotalItensComprados(), lista.calcularTotalLista());
    }

    private static listaCompras selecionarLista() {
        if (repositorioListas.isEmpty()) {
            System.out.println("Nenhuma lista cadastrada no sistema ainda.\n");
            return null;
        }

        System.out.println("Listas disponíveis:");
        for (int i = 0; i < repositorioListas.size(); i++) {
            System.out.println((i + 1) + ". " + repositorioListas.get(i).getNome());
        }
        System.out.print("Selecione o número da lista: ");
        try {
            int indice = Integer.parseInt(scanner.nextLine()) - 1;
            if (indice >= 0 && indice < repositorioListas.size()) {
                return repositorioListas.get(indice);
            }
        } catch (NumberFormatException e) {
        }
        System.out.println("Seleção inválida.\n");
        return null;
    }
}