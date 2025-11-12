package dados;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Filme implements Serializable{
    private static final long serialVersionUID = 1L;

    private int id;
    private String titulo;
    private String genero;
    private int duracao;
    private int anoLancamento;
    private List<Ator> elencoPrincipal = new ArrayList<>();
    private List<Ator> elencoSecundario = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String duracaoHorasMinutos() {
        int horas = duracao / 60;
        int minutos = duracao % 60;

        if (duracao == 0) {
            return "Duração Inválida!\nMotivo: duração inexistente\nDigite um valor a partir de 1";
        }

        if (duracao >= 60) {
            if ((duracao % 60) == 0) {
                return horas + "h";
            } else {
                return horas + "h " + minutos + "m";
            }
        } else {
            return minutos + "m";
        }
    }

    public int getAno() {
        return anoLancamento;
    }

    public void setAno(int anoLancamento) {
        int anoAtual = LocalDate.now().getYear();

        if (anoLancamento < 1888) {
            throw new IllegalArgumentException(
                    "Ano inválido!\nMotivo: primeiro filme registrado na história foi lançado em 1888.\nDigite um valor entre 1888 até "
                            + anoAtual);
        }
        if (anoLancamento > anoAtual) {
            throw new IllegalArgumentException("Ano inválido!\nMotivo: ultrapassa o ano de " + anoAtual
                    + ".\nDigite um valor entre 1888 até " + anoAtual);
        }
        this.anoLancamento = anoLancamento;
    }

    public List<Ator> getElencoPrincipal() {
        return elencoPrincipal;
    }

    public void setElencoPrincipal(List<Ator> elencoPrincipal) {
        this.elencoPrincipal = elencoPrincipal;
    }

    public void adicionarElencoPrincipal(Ator ator) {
        elencoPrincipal.add(ator);
    }

    public List<Ator> getElencoSecundario() {
        return elencoSecundario;
    }

    public void setElencoSecundario(List<Ator> elencoSecundario) {
        this.elencoSecundario = elencoSecundario;
    }

    public void adicionarElencoSecundario(Ator ator) {
        elencoSecundario.add(ator);
    }

    @Override
    public String toString() {
        StringBuilder atoresPrincipais = new StringBuilder();
        StringBuilder atoresSecundarios = new StringBuilder();

        for (Ator ator : elencoPrincipal) {
            atoresPrincipais.append(ator.resumoElenco()).append("\n");
        }

        for (Ator ator : elencoSecundario) {
            atoresSecundarios.append(ator.resumoElenco()).append("\n");
        }

        return "ID : " + id + "\n" +
                "Título: " + titulo + "\n" +
                "Gênero: " + genero + "\n" +
                "Duração: " + duracaoHorasMinutos() + "\n" +
                "Ano de Lançamento: " + anoLancamento + "\n" +
                "Elenco Principal: " + atoresPrincipais.toString() + "\n" +
                "Elenco Secundário: " + atoresSecundarios.toString();
    }
}