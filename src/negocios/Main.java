package negocios;

import dados.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        List<Filme> listaFilmes = new ArrayList<>();
        List<Serie> listaSeries = new ArrayList<>();
        List<Episodio> listaEpisodios = new ArrayList<>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("--------\nM E N U\n--------\n");
            System.out.println("1 - Cadastrar filme");
            System.out.println("2 - Cadastrar série");
            System.out.println("3 - Cadastrar episódio");
            System.out.println("4 - Excluir filme, série ou episódio");
            System.out.println("5 - Listar filmes");
            System.out.println("6 - Listar séries");
            System.out.println("7 - Listar episódios");
            System.out.println("8 - Ver informações detalhadas de filmes, séries e episódios");
            System.out.println("0 - Encerrar sessão");
            System.out.print("\nSelecione a opção desejada: ");
            opcao = teclado.nextInt();
            teclado.nextLine();
            System.out.println();

            switch (opcao) {
                case 0:
                    System.out.println("Encerrando programa");
                    break;

                case 1:
                    opcao = -1;
                    System.out.println("-----------------------\nCADASTRO\n-----------------------\n");
                    System.out.println("1 - Cadastrar filme");
                    System.out.println("2 - Cadastrar série");
                    System.out.println("3 - Cadastrar episódio");
                    System.out.println("0 - Encerrar sessão");
                    System.out.print("\nSelecione a opção desejada: ");
                    opcao = teclado.nextInt();
                    teclado.nextLine();

                    switch (opcao) {
                        case 0:
                            System.out.println("Encerrando programa");
                            break;

                        case 1:
                            System.out.println("-----------------------\nCADASTRAMENTO DE FILME\n-----------------------\n");
                            Filme filme = new Filme();
                            System.out.print("Título: ");
                            filme.setTitulo(teclado.nextLine());
                            System.out.print("Gênero: ");
                            filme.setGenero(teclado.nextLine());
                            System.out.print("Duração (em minutos): ");
                            filme.setDuracao(teclado.nextInt());
                            teclado.nextLine();
                            System.out.print("Ano de lançamento: ");
                            filme.setAno(teclado.nextInt());
                            teclado.nextLine();

                            listaFilmes.add(filme);
                            salvarFilme(filme, teclado);

                            break;

                        case 2:
                            System.out.println("-----------------------\nCADASTRAMENTO DE SÉRIE\n-----------------------\n");
                            Serie serie = new Serie();
                            System.out.print("Título: ");
                            serie.setTitulo(teclado.nextLine());
                            System.out.print("Gênero: ");
                            serie.setGenero(teclado.nextLine());
                            System.out.print("Quantidade de temporadas: ");
                            serie.setTemporadas(teclado.nextInt());
                            teclado.nextLine();
                            System.out.print("Ano de lançamento: ");
                            serie.setAno(teclado.nextInt());
                            teclado.nextLine();

                            listaSeries.add(serie);
                            salvarSerie(serie, teclado);

                            break;
                        case 3:
                            System.out.println("--------------------------\nCADASTRAMENTO DE EPISÓDIO\n--------------------------\n");
                            Episodio episodio = new Episodio();
                            System.out.print("Título: ");
                            episodio.setTitulo(teclado.nextLine());
                            System.out.print("Número do episódio: ");
                            episodio.setNumeroEpisodio(teclado.nextInt());
                            teclado.nextLine();
                            System.out.print("Número da temporada: ");
                            episodio.setNumeroTemporada(teclado.nextInt());
                            teclado.nextLine();
                            System.out.print("Duração do episódio (em minutos): ");
                            episodio.setDuracao(teclado.nextInt());
                            teclado.nextLine();

                            listaEpisodios.add(episodio);
                            salvarEpisodio(episodio, teclado);
                            break;
                    }

                case 2:

                    break;
                case 3:

                    break;

                case 4:
                    System.out.println("--------------------------------\nEXCLUIR\n--------------------------------\n");
                    System.out.println("Selecione qual categoria será excluída: ");
                    System.out.println("1 - Filme");
                    System.out.println("2 - Série");
                    System.out.println("3 - Episódio");
                    System.out.print("\nSelecione a opção desejada: ");
                    opcao = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println();
                    switch (opcao) {
                        case 1:
                            if (listaFilmes.isEmpty()) {
                                System.out.println("Lista de filmes inválida!\nMotivo: não existem filmes cadastrados.");
                                break;
                            }
                            for (int i = 0; i < listaFilmes.size(); i++) {
                                System.out.println((i + 1) + " - " + listaFilmes.get(i).getTitulo());
                            }
                            System.out.print("Número do filme que será excluído: ");
                            int excluirFilme = teclado.nextInt();
                            teclado.nextLine();
                            if (excluirFilme >= 1 && excluirFilme <= listaFilmes.size()) {
                                Filme filmeRemovido = listaFilmes.remove(excluirFilme - 1);
                                System.out.println("Filme \"" + filmeRemovido.getTitulo() + "\" removido com sucesso!");
                                removerDoCatalogo("filme", filmeRemovido.getTitulo());
                            } else {
                                System.out.println("Número inválido!");
                            }
                            break;
                        case 2:
                            if (listaSeries.isEmpty()) {
                                System.out.println("Lista de séries inválida!\nMotivo: não existem séries cadastradas.");
                                break;
                            }
                            for (int i = 0; i < listaSeries.size(); i++) {
                                System.out.println((i + 1) + " - " + listaSeries.get(i).getTitulo());
                            }
                            System.out.print("Número da série que será excluída: ");
                            int excluirSerie = teclado.nextInt();
                            teclado.nextLine();
                            if (excluirSerie >= 1 && excluirSerie <= listaSeries.size()) {
                                Serie serieRemovida = listaSeries.remove(excluirSerie - 1);
                                System.out.println("Série \"" + serieRemovida.getTitulo() + "\" removida com sucesso!");
                                removerDoCatalogo("série", serieRemovida.getTitulo());
                            } else {
                                System.out.println("Número inválido!");
                            }
                            break;
                        case 3:
                            if (listaEpisodios.isEmpty()) {
                                System.out.println("Lista de episódios inválida!\nMotivo: não existem episódios cadastrados.");
                                break;
                            }
                            for (int i = 0; i < listaEpisodios.size(); i++) {
                                System.out.println((i + 1) + " - " + listaEpisodios.get(i).getTitulo() + " - Temporada: "
                                        + listaEpisodios.get(i).getNumeroTemporada() + " - Episódio "
                                        + listaEpisodios.get(i).getNumeroEpisodio());
                            }
                            System.out.print("Número do episódio que será excluído: ");
                            int excluirEpisodio = teclado.nextInt();
                            teclado.nextLine();
                            if (excluirEpisodio >= 1 && excluirEpisodio <= listaEpisodios.size()) {
                                Episodio epRemovido = listaEpisodios.remove(excluirEpisodio - 1);
                                System.out.println("Episódio \"" + epRemovido.getTitulo() + "\" removido com sucesso!");
                                removerDoCatalogo("episódio", epRemovido.getTitulo());
                            } else {
                                System.out.println("Número inválido!");
                            }
                            break;
                        default:
                            break;
                    }
                    break;

                case 5:
                    listarFilmes(listaFilmes);
                    break;

                case 6:
                    listarSeries(listaSeries);
                    break;

                case 7:
                    listarEpisódios(listaEpisodios);
                    break;

                case 8:
                    System.out.println("\n----------\nDETALHES DE FILMES, SÉRIES E EPISÓDIOS\n----------\n");
                    System.out.println("1 - Filme");
                    System.out.println("2 - Série");
                    System.out.println("3 - Episódio");
                    System.out.print("\nSelecione a opção desejada: ");
                    opcao = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println();
                    switch (opcao) {
                        case 1:
                            if (listaFilmes.isEmpty()) {
                                System.out.println("Nenhum filme cadastrado!\n");
                                break;
                            }
                            for (int i = 0; i < listaFilmes.size(); i++) {
                                System.out.println((i + 1) + " - " + listaFilmes.get(i).getTitulo());
                            }
                            System.out.print("Escolha o filme: ");
                            int escolhaFilme = teclado.nextInt();
                            teclado.nextLine();
                            if (escolhaFilme >= 1 && escolhaFilme <= listaFilmes.size()) {
                                Filme f = listaFilmes.get(escolhaFilme - 1);
                                System.out.println("\nTítulo: " + f.getTitulo() + "\nGênero: " + f.getGenero() +
                                        "\nDuração: " + f.duracaoHorasMinutos() + "\nAno de lançamento: " +
                                        f.getAno() + "\n");
                            } else {
                                System.out.println("Número inválido!\n");
                            }
                            break;
                        case 2:
                            if (listaSeries.isEmpty()) {
                                System.out.println("Nenhuma série cadastrada!\n");
                                break;
                            }
                            for (int i = 0; i < listaSeries.size(); i++) {
                                System.out.println((i + 1) + " - " + listaSeries.get(i).getTitulo());
                            }
                            System.out.print("Escolha a série: ");
                            int escolhaSerie = teclado.nextInt();
                            teclado.nextLine();
                            if (escolhaSerie >= 1 && escolhaSerie <= listaSeries.size()) {
                                Serie s = listaSeries.get(escolhaSerie - 1);
                                System.out.println("\nTítulo: " + s.getTitulo() + "\nGênero: " + s.getGenero() +
                                        "\nTemporadas: " + s.getTemporadas() + "\nEpisódios: " +
                                        s.quantidadeEpisodios() + "\nDuração total: " + s.duracaoHorasMinutos() +
                                        "\nAno de lançamento: " + s.getAno() + "\n");
                            } else {
                                System.out.println("Número inválido!\n");
                            }
                            break;
                        case 3:
                            if (listaEpisodios.isEmpty()) {
                                System.out.println("Nenhum episódio cadastrado!\n");
                                break;
                            }
                            for (int i = 0; i < listaEpisodios.size(); i++) {
                                System.out.println((i + 1) + " - " + listaEpisodios.get(i).getTitulo());
                            }
                            System.out.print("Escolha o episódio: ");
                            int escolhaEpisodio = teclado.nextInt();
                            teclado.nextLine();
                            if (escolhaEpisodio >= 1 && escolhaEpisodio <= listaEpisodios.size()) {
                                Episodio e = listaEpisodios.get(escolhaEpisodio - 1);
                                System.out.println("\nTítulo: " + e.getTitulo() + "\nTemporada: " + e.getNumeroTemporada() +
                                        "\nEpisódio: " + e.getNumeroEpisodio() + "\nDuração: " + e.duracaoHorasMinutos() +
                                        "\nSérie pertencente: " + e.getSeriePertence() + "\n");
                            } else {
                                System.out.println("Número inválido!\n");
                            }
                            break;
                        default:
                            System.out.println("Opção inválida!\n");
                            break;
                    }
                    break;

                default:
                    break;
            }

        }
    }

    private static Ator adicionarAtor(Scanner teclado) {
        Ator ator = new Ator();
        System.out.print("Nome do ator: ");
        ator.setNome(teclado.nextLine());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        boolean verificador = false;
        LocalDate dataNascimento = null;
        while (!verificador) {
            System.out.print("Data de nascimento do ator (DD-MM-AAAA): ");
            String data = teclado.nextLine();
            try {
                dataNascimento = LocalDate.parse(data, formatter);
                verificador = true;
            } catch (DateTimeException e) {
                System.out.println("Data inválida! Verifique se o dia e mês existem e se está no formato DD-MM-AAAA.");
            }
        }
        System.out.print("Sexo do ator: ");
        ator.setSexo(teclado.nextLine());
        ator.setDataNascimento(dataNascimento);
        return ator;
    }

    private static void salvarFilme(Filme filme, Scanner teclado) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("catalogo.txt", true))) {
            bw.write("\n\n----------------\nCategoria: filme\n----------------\n");
            bw.write("Título: " + filme.getTitulo() + "\nGênero: " + filme.getGenero() +
                    "\nDuração: " + filme.duracaoHorasMinutos() +
                    "\nAno de lançamento: " + filme.getAno() + "\n");

            System.out.print("Quantidade de atores principais: ");
            int qtdPrincipais = teclado.nextInt();
            teclado.nextLine();

            bw.write("-----------------\nAtores Principais\n-----------------\n");
            for (int i = 0; i < qtdPrincipais; i++) {
                System.out.println("\n--- Ator principal " + (i + 1) + " ---");
                Ator ator = adicionarAtor(teclado);
                filme.adicionarElencoPrincipal(ator);
                bw.write((i + 1) + "° - " + ator.getNome() + " - " + ator.getCalcularIdade() +
                        " anos - " + ator.getSexo() + "\n");
            }

            System.out.print("\nQuantidade de atores secundários: ");
            int qtdSecundarios = teclado.nextInt();
            teclado.nextLine();

            bw.write("------------------\nAtores Secundários\n------------------\n");
            for (int j = 0; j < qtdSecundarios; j++) {
                System.out.println("\n--- Ator secundário " + (j + 1) + " ---");
                Ator ator = adicionarAtor(teclado);
                filme.adicionarElencoSecundario(ator);
                bw.write((j + 1) + "° - " + ator.getNome() + " - " + ator.getCalcularIdade() +
                        " anos - " + ator.getSexo() + "\n");
            }

            bw.newLine();
            System.out.println("\nFilme salvo com sucesso no Catálogo!\n");
        } catch (IOException e) {
            System.out.println("Erro ao salvar o filme: " + e.getMessage());
        }
    }

    private static List<Serie> catalogoSeries = new ArrayList<>();

    private static void salvarSerie(Serie serie, Scanner teclado) {
        catalogoSeries.add(serie);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("catalogo.txt", true))) {
            bw.write("\n\n----------------\nCategoria: série\n----------------\n");
            bw.write("Título: " + serie.getTitulo() + "\nGênero: " + serie.getGenero() + "\nQuantidade de temporadas: "
                    + serie.getTemporadas() + "\nQuantidade de episódios: " + serie.quantidadeEpisodios()
                    + "\nDuração total: " + serie.duracaoHorasMinutos() + "\nAno de Lançamento: " + serie.getAno()
                    + "\n");

            System.out.print("Quantidade de atores principais: ");
            int qtdPrincipais = teclado.nextInt();
            teclado.nextLine();

            bw.write("-----------------\nAtores Principais\n-----------------\n");
            for (int i = 0; i < qtdPrincipais; i++) {
                System.out.println("\n--- Ator principal " + (i + 1) + " ---");
                Ator ator = adicionarAtor(teclado);
                serie.adicionarElencoPrincipal(ator);
                bw.write((i + 1) + "° - " + ator.getNome() + " - " + ator.getCalcularIdade() +
                        " anos - " + ator.getSexo() + "\n");
            }

            System.out.print("\nQuantidade de atores secundários: ");
            int qtdSecundarios = teclado.nextInt();
            teclado.nextLine();

            bw.write("------------------\nAtores Secundários\n------------------\n");
            for (int j = 0; j < qtdSecundarios; j++) {
                System.out.println("\n--- Ator secundário " + (j + 1) + " ---");
                Ator ator = adicionarAtor(teclado);
                serie.adicionarElencoSecundario(ator);
                bw.write((j + 1) + "° - " + ator.getNome() + " - " + ator.getCalcularIdade() +
                        " anos - " + ator.getSexo() + "\n");
            }

            bw.newLine();
            System.out.println("\nSérie salva com sucesso no Catálogo!\n");
        } catch (IOException e) {
            System.out.println("Erro ao salvar a série: " + e.getMessage());
        }
    }

    private static void salvarEpisodio(Episodio episodio, Scanner teclado) {
        System.out.print("Digite o nome da série a que o episódio pertence: ");
        String nomeSerie = teclado.nextLine();

        Serie serieEncontrada = null;
        for (Serie s : catalogoSeries) {
            if (s.getTitulo().equalsIgnoreCase(nomeSerie)) {
                serieEncontrada = s;
                break;
            }
        }

        if (serieEncontrada == null) {
            System.out.println("\nSérie " + nomeSerie + " não encontrada!");
            System.out.print("Deseja cadastrar essa série agora? (s/n): ");
            String opcao = teclado.nextLine();

            if (opcao.equalsIgnoreCase("s")) {
                Serie nova = new Serie();
                System.out.print("Título da nova série: ");
                nova.setTitulo(teclado.nextLine());
                nomeSerie = nova.getTitulo();
                System.out.print("Gênero: ");
                nova.setGenero(teclado.nextLine());
                System.out.print("Ano de lançamento: ");
                nova.setAno(teclado.nextInt());
                teclado.nextLine();
                System.out.print("Número de temporadas: ");
                nova.setTemporadas(teclado.nextInt());
                teclado.nextLine();
                salvarSerie(nova, teclado);
                serieEncontrada = nova;
            } else {
                System.out.println("Encerrando cadastro de episódio.\n");
                return;
            }
        }

        episodio.setSeriePertence(serieEncontrada.getTitulo());
        serieEncontrada.adicionarEpisodios(episodio);

        atualizarSerieNoCatalogo(serieEncontrada);

        System.out.println("\nEpisódio adicionado à série \"" + serieEncontrada.getTitulo() + "\" com sucesso!\n");
    }

    private static void atualizarSerieNoCatalogo(Serie serieAtualizada) {
        String caminho = "catalogo.txt";
        try {
            List<String> linhas = java.nio.file.Files.readAllLines(java.nio.file.Paths.get(caminho));

            StringBuilder sb = new StringBuilder();
            boolean dentroBloco = false;
            boolean substituido = false;
            List<String> blocoAtual = new ArrayList<>();

            for (String linha : linhas) {
                // Detecta início de um bloco de série
                if (linha.trim().equalsIgnoreCase("----------------")) {
                    blocoAtual.clear();
                    blocoAtual.add(linha);
                    dentroBloco = true;
                    continue;
                }

                if (dentroBloco) {
                    blocoAtual.add(linha);

                    // Detecta o fim de um bloco (próximas linhas começam outro ou fim do arquivo)
                    if (linha.trim().equalsIgnoreCase("----------------") || linha.toLowerCase().contains("categoria: filme")
                            || linha.toLowerCase().contains("categoria: episódio")) {

                        // Verifica se o bloco é a série que deve ser atualizada
                        boolean ehSerie = blocoAtual.stream().anyMatch(l -> l.toLowerCase().contains("categoria: série"));
                        boolean tituloCorreto = blocoAtual.stream().anyMatch(l ->
                                l.toLowerCase().startsWith("título:") &&
                                        l.substring(l.indexOf(":") + 1).trim().equalsIgnoreCase(serieAtualizada.getTitulo())
                        );

                        if (ehSerie && tituloCorreto) {
                            sb.append(gerarTextoSerie(serieAtualizada)).append("\n");
                            substituido = true;
                        } else {
                            for (String linhaBloco : blocoAtual) {
                                sb.append(linhaBloco).append("\n");
                            }
                        }

                        dentroBloco = false;
                        blocoAtual.clear();
                    }

                } else {
                    sb.append(linha).append("\n");
                }
            }

            if (!substituido) {
                System.out.println("⚠Série \"" + serieAtualizada.getTitulo() + "\" não encontrada no catálogo.");
                return;
            }

            java.nio.file.Files.write(java.nio.file.Paths.get(caminho), sb.toString().getBytes());
            System.out.println("Série \"" + serieAtualizada.getTitulo() + "\" atualizada com sucesso no catálogo!");

        } catch (IOException e) {
            System.out.println("Erro ao atualizar série no catálogo: " + e.getMessage());
        }
    }


    private static String gerarTextoSerie(Serie serie) {
        StringBuilder sb = new StringBuilder();

        sb.append("\n----------------\nCategoria: série\n----------------\n");
        sb.append("Título: ").append(serie.getTitulo()).append("\n");
        sb.append("Gênero: ").append(serie.getGenero()).append("\n");
        sb.append("Quantidade de temporadas: ").append(serie.getTemporadas()).append("\n");
        sb.append("Quantidade de episódios: ").append(serie.quantidadeEpisodios()).append("\n");
        sb.append("Duração total: ").append(serie.duracaoHorasMinutos()).append("\n");
        sb.append("Ano de Lançamento: ").append(serie.getAno()).append("\n");

        sb.append("------------------\nEpisódios\n------------------\n");
        for (Episodio ep : serie.getEpisodios()) {
            sb.append("Título: ").append(ep.getTitulo())
                    .append(" | Temp ").append(ep.getNumeroTemporada())
                    .append(" Ep ").append(ep.getNumeroEpisodio())
                    .append(" | Duração: ").append(ep.duracaoHorasMinutos())
                    .append("\n");
        }

        sb.append("-----------------\nAtores Principais\n-----------------\n");
        for (Ator ator : serie.getElencoPrincipal()) {
            sb.append(ator.getNome()).append(" - ")
                    .append(ator.getCalcularIdade()).append(" anos - ")
                    .append(ator.getSexo()).append("\n");
        }

        sb.append("------------------\nAtores Secundários\n------------------\n");
        for (Ator ator : serie.getElencoSecundario()) {
            sb.append(ator.getNome()).append(" - ")
                    .append(ator.getCalcularIdade()).append(" anos - ")
                    .append(ator.getSexo()).append("\n");
        }

        return sb.toString();
    }

    private static void removerDoCatalogo(String categoria, String titulo) {
        try {
            String caminho = "catalogo.txt";
            List<String> linhas = java.nio.file.Files.readAllLines(java.nio.file.Paths.get(caminho));
            StringBuilder sb = new StringBuilder();

            boolean dentroDoBloco = false;
            boolean removerBloco = false;
            String categoriaAtual = "";

            for (int i = 0; i < linhas.size(); i++) {
                String linha = linhas.get(i);
                String linhaMin = linha.toLowerCase().trim();

                // Detecta início de uma categoria
                if (linhaMin.contains("categoria:")) {
                    categoriaAtual = linhaMin.replace("categoria:", "").trim();
                    dentroDoBloco = true;
                    removerBloco = false;
                }

                // Detecta o título dentro do bloco atual
                if (dentroDoBloco && linhaMin.startsWith("título:")) {
                    String tituloLinha = linha.substring(linha.indexOf(":") + 1).trim();
                    if (tituloLinha.equalsIgnoreCase(titulo) && categoriaAtual.equalsIgnoreCase(categoria)) {
                        removerBloco = true;
                    }
                }

                // Detecta fim de bloco (próxima categoria ou fim do arquivo)
                boolean fimDeBloco = (linhaMin.contains("categoria:") && i != 0 && !linhas.get(i - 1).trim().isEmpty()) ||
                        (i == linhas.size() - 1);

                if (fimDeBloco) {
                    if (!removerBloco) {
                        sb.append(linha).append("\n");
                    }
                    dentroDoBloco = false;
                    continue;
                }

                // Se não estamos removendo, copia a linha
                if (!removerBloco) {
                    sb.append(linha).append("\n");
                }
            }

            java.nio.file.Files.write(java.nio.file.Paths.get(caminho), sb.toString().getBytes());
            System.out.println("Item \"" + titulo + "\" da categoria \"" + categoria + "\" removido com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao remover item do catálogo: " + e.getMessage());
        }
    }



    private static void atualizarFilmes(List<Filme> filmes) {
        for (Filme f : filmes) {
            removerDoCatalogo("filme", f.getTitulo());
        }
    }

    private static void atualizarSeries(List<Serie> series) {
        for (Serie s : series) {
            removerDoCatalogo("série", s.getTitulo());
        }
    }

    private static void atualizarEpisodios(List<Episodio> episodios) {
        for (Episodio e : episodios) {
            removerDoCatalogo("episódio", e.getTitulo());
        }
    }


    private static void listarFilmes(List<Filme> filmes) {
        System.out.println("\n----------\nFILMES CADASTRADOS\n-----------\n");
        String caminho = "catalogo.txt";

        try {
            List<String> linhas = java.nio.file.Files.readAllLines(java.nio.file.Paths.get(caminho));
            boolean dentroDeFilme = false;
            boolean encontrou = false;

            for (String linha : linhas) {
                String linhaLower = linha.toLowerCase().trim();

                // Detecta o início do bloco de filme
                if (linhaLower.contains("categoria: filme")) {
                    dentroDeFilme = true;
                    System.out.println("----------------");
                    continue;
                }

                // Detecta o início de outra categoria (fim do filme)
                if (linhaLower.contains("categoria: série") || linhaLower.contains("categoria: episódio")) {
                    dentroDeFilme = false;
                    System.out.println("------------------------\n");
                }

                if (dentroDeFilme) {
                    // Mostra todas as linhas do filme até outra categoria
                    if (!linha.trim().isEmpty()) {
                        System.out.println(linha);
                        encontrou = true;
                    }
                }
            }

            if (!encontrou)
                System.out.println("Nenhum filme cadastrado!\n");

        } catch (IOException e) {
            System.out.println("Erro ao ler o catálogo: " + e.getMessage());
        }
    }


    private static void listarSeries(List<Serie> series) {
        System.out.println("\n----------\nSÉRIES CADASTRADAS\n----------\n");
        String caminho = "catalogo.txt";

        try {
            List<String> linhas = java.nio.file.Files.readAllLines(java.nio.file.Paths.get(caminho));
            boolean dentroDeSerie = false;
            boolean encontrou = false;

            for (String linha : linhas) {
                if (linha.toLowerCase().contains("categoria: série")) {
                    dentroDeSerie = true;
                    System.out.println("----------------");
                } else if (linha.toLowerCase().contains("categoria:") && !linha.toLowerCase().contains("série")) {
                    dentroDeSerie = false;
                    System.out.println("------------------------\n");
                }

                if (dentroDeSerie) {
                    System.out.println(linha);
                    encontrou = true;
                }
            }

            if (!encontrou)
                System.out.println("Nenhuma série cadastrada!\n");

        } catch (IOException e) {
            System.out.println("Erro ao ler o catálogo: " + e.getMessage());
        }
    }


    private static void listarEpisódios(List<Episodio> episodios) {
        System.out.println("\n----------\nEPISÓDIOS CADASTRADOS\n----------\n");
        String caminho = "catalogo.txt";

        try {
            List<String> linhas = java.nio.file.Files.readAllLines(java.nio.file.Paths.get(caminho));
            boolean dentroDeEpisodio = false;
            boolean encontrou = false;

            for (String linha : linhas) {
                if (linha.toLowerCase().contains("categoria: episódio")) {
                    dentroDeEpisodio = true;
                    System.out.println("----------------");
                } else if (linha.toLowerCase().contains("categoria:") && !linha.toLowerCase().contains("episódio")) {
                    dentroDeEpisodio = false;
                    System.out.println("------------------------\n");
                }

                if (dentroDeEpisodio) {
                    System.out.println(linha);
                    encontrou = true;
                }
            }

            if (!encontrou)
                System.out.println("Nenhum episódio cadastrado!\n");

        } catch (IOException e) {
            System.out.println("Erro ao ler o catálogo: " + e.getMessage());
        }
    }

}
