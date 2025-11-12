package dados;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Catalogo {

    private static final String ARQUIVO_FILMES = "filmes.dat";
    private static final String ARQUIVO_SERIES = "series.dat";
    private static final String ARQUIVO_EPISODIOS = "episodios.dat";

    public static void ensureCatalogExists() throws IOException {
        createFileIfNotExists(ARQUIVO_FILMES, new ArrayList<Filme>());
        createFileIfNotExists(ARQUIVO_SERIES, new ArrayList<Serie>());
        createFileIfNotExists(ARQUIVO_EPISODIOS, new ArrayList<Episodio>());
    }

    private static <T> void createFileIfNotExists(String path, List<T> emptyList) throws IOException {
        File file = new File(path);
        if (!file.exists()) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                oos.writeObject(emptyList);
            }
        }
    }

    public static void saveFilme(Filme filme) throws IOException {
        List<Filme> filmes = loadFilmes();
        filmes.add(filme);
        saveListToFile(filmes, ARQUIVO_FILMES);
    }

    @SuppressWarnings("unchecked")
    public static List<Filme> loadFilmes() {
        return loadListFromFile(ARQUIVO_FILMES);
    }

    public static void saveSerie(Serie serie) throws IOException {
        List<Serie> series = loadSeries();
        series.add(serie);
        saveListToFile(series, ARQUIVO_SERIES);
    }

    @SuppressWarnings("unchecked")
    public static List<Serie> loadSeries() {
        return loadListFromFile(ARQUIVO_SERIES);
    }

    public static void saveEpisodio(Episodio ep) throws IOException {
        List<Episodio> eps = loadEpisodios();
        eps.add(ep);
        saveListToFile(eps, ARQUIVO_EPISODIOS);
    }

    @SuppressWarnings("unchecked")
    public static List<Episodio> loadEpisodios() {
        return loadListFromFile(ARQUIVO_EPISODIOS);
    }

    public static void removeItem(String categoria, String titulo) throws IOException {
        switch (categoria.toLowerCase()) {
            case "filme" -> {
                List<Filme> filmes = loadFilmes();
                filmes.removeIf(f -> f.getTitulo().equalsIgnoreCase(titulo));
                saveListToFile(filmes, ARQUIVO_FILMES);
            }
            case "série" -> {
                List<Serie> series = loadSeries();
                series.removeIf(s -> s.getTitulo().equalsIgnoreCase(titulo));
                saveListToFile(series, ARQUIVO_SERIES);
            }
            case "episódio" -> {
                List<Episodio> eps = loadEpisodios();
                eps.removeIf(e -> e.getTitulo().equalsIgnoreCase(titulo));
                saveListToFile(eps, ARQUIVO_EPISODIOS);
            }
        }
    }

    public static List<String> collectByCategory(String categoria) {
        List<String> lines = new ArrayList<>();
        switch (categoria.toLowerCase()) {
            case "filme" -> loadFilmes().forEach(f -> lines.add(f.toString()));
            case "série" -> loadSeries().forEach(s -> lines.add(s.toString()));
            case "episódio" -> loadEpisodios().forEach(e -> lines.add(e.toString()));
        }
        return lines;
    }

    private static <T> void saveListToFile(List<T> list, String path) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(list);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T> List<T> loadListFromFile(String path) {
        File file = new File(path);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<T>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
