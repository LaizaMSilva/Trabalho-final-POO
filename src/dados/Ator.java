package dados;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Ator implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nome;
    private LocalDate dataNascimento;
    private String sexo;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "Nome inválido!\nMotivo: Nome vazio.\nDigite um nome usando apenas letras e espaços");
        }

        for (char c : nome.toCharArray()) {
            if (!Character.isLetter(c) && !Character.isSpaceChar(c)) {
                throw new IllegalArgumentException(
                        "Nome inválido!\nMotivo: Nome contém números e símbolos.\nDigite um nome usando apenas letras e espaços");
            }
        }

        this.nome = nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        LocalDate dataAtual = LocalDate.now();
        LocalDate ultimaData = LocalDate.of(1900, 1, 1);

        if (dataNascimento.isAfter(dataAtual)) {
            throw new IllegalArgumentException(
                    "Data inválida!\nMotivo: esta data está no futuro\nColocar uma data entre 1900 até " + dataAtual
                            + ".");
        }

        if (dataNascimento.isBefore(ultimaData)) {
            throw new IllegalArgumentException(
                    "Data inválida!\nMotivo: Antecede a data de 1900\nColocar uma data entre 1900 até " + dataAtual
                            + ".");
        }

        this.dataNascimento = dataNascimento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getCalcularIdade() {
        return Period.between(this.dataNascimento, LocalDate.now()).getYears();
    }

    @Override
    public String toString() {
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "ID: " + id + "\n" +
                "Nome: " + nome + "\n" +
                "Data de nascimento: " + dataNascimento.format(formatoData) + "\n" +
                "Sexo: " + sexo;
    }

    public String resumoElenco() {
        return nome + " - " + getCalcularIdade() + " anos - " + sexo;
    }
}
