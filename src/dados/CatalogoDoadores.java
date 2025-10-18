package dados;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CatalogoDoadores {
    private List<Doador> doadores;

    public CatalogoDoadores() {
        doadores = new ArrayList<>();
    }

    public List<String> lerArquivoDoadores(Path path) {
        List<String> saidas = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(path, Charset.defaultCharset())) {
            String linha;

            br.readLine();

            while ((linha = br.readLine()) != null) {
                if (linha.isBlank()) {
                    saidas.add("1:ERRO:formato invalido.");
                    continue;
                }

                try (Scanner sc = new Scanner(linha)) {
                    sc.useDelimiter(";");

                    String nome = sc.next();
                    String email = sc.next();

                    Doador d = new Doador(nome, email);

                    if (cadastrarDoadores(d)) {
                        saidas.add("1:" + nome + "," + email);
                    } else {
                        saidas.add("1:ERRO:doador repetido.");
                    }
                } catch (NoSuchElementException e) {
                    saidas.add("1:ERRO:formato invalido.");
                }
            }
        } catch (IOException e) {
            saidas.add("1:ERRO:formato invalido.");
        }

        return saidas;
    }

    public String lerDadosEntradaDoador(Path pathDadosEntrada) {
        try (BufferedReader br = Files.newBufferedReader(pathDadosEntrada, Charset.defaultCharset())) {
            String email = br.readLine();

            if (email == null || email.isBlank()) {
                return "4:ERRO:e-mail inexistente.";
            }

            Doador d = encontrarDoador(email);

            if (d == null) {
                return "4:ERRO:e-mail inexistente.";
            }

            return "4:" + d.getNome() + "," + d.getEmail();
        } catch (IOException e) {
            return "4:ERRO:e-mail inexistente.";
        }
    }

    public boolean cadastrarDoadores(Doador adicionado) {
        if (doadorRepetido(adicionado)) {
            return false;
        }

        doadores.add(adicionado);
        return true;
    }

    public boolean doadorRepetido(Doador doadorComparar) {
        String emailComparar = doadorComparar.getEmail();

        for (Doador d : doadores) {
            if (emailComparar.equals(d.getEmail())) {
                return true;
            }
        }

        return false;
    }

    public Doador encontrarDoador(String email) {
        for (Doador d : doadores) {
            if (email.equals(d.getEmail())) {
                return d;
            }
        }

        return null;
    }

    public List<Doador> listarTodosOsDoadores() {
        return new ArrayList<>(doadores);
    }
}
