package dados;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CatalogoDoacoes {
    private List<Doacao> doacoes;

    public CatalogoDoacoes() {
        doacoes = new ArrayList<>();
    }

    public List<String> lerArquivoPereciveis(Path path, CatalogoDoadores catalogoDoadores) {
        List<String> saidas = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(path, Charset.defaultCharset())) {
            String linha;

            br.readLine();

            while ((linha = br.readLine()) != null) {
                if (linha.isBlank()) {
                    saidas.add("2:ERRO:formato invalido.");
                    continue;
                }

                try (Scanner sc = new Scanner(linha)) {
                    sc.useDelimiter(";");

                    String descricao = sc.next();
                    double valor = Double.parseDouble(sc.next());
                    int quantidade = Integer.parseInt(sc.next());
                    String doadorEmail = sc.next();
                    Doador doador = catalogoDoadores.encontrarDoador(doadorEmail);
                    String tipoPerecivelString = sc.next();
                    TipoPerecivel tipoPerecivel = TipoPerecivel.getTipoPerecivel(tipoPerecivelString);
                    int validade = Integer.parseInt(sc.next());

                    if (tipoPerecivel == null) {
                        saidas.add("2:ERRO:tipo invalido.");
                        continue;
                    }

                    if (doador == null) {
                        saidas.add("2:ERRO:doador inexistente.");
                        continue;
                    }

                    Perecivel p = new Perecivel(descricao, valor, quantidade, doador, tipoPerecivel, validade);

                    cadastrarDoacoes(p);
                    saidas.add("2:" + descricao + "," + valor + "," + quantidade + "," + tipoPerecivel.getNome() + "," + validade);
                } catch (NumberFormatException | NoSuchElementException e) {
                    saidas.add("2:ERRO:formato invalido.");
                }
            }
        } catch (IOException e) {
            saidas.add("2:ERRO:formato invalido.");
        }

        return saidas;
    }

    public List<String> lerArquivoDuraveis(Path path, CatalogoDoadores catalogoDoadores) {
        List<String> saidas = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(path, Charset.defaultCharset())) {
            String linha;

            br.readLine();

            while ((linha = br.readLine()) != null) {
                if (linha.isBlank()) {
                    saidas.add("3:ERRO:formato invalido.");
                    continue;
                }

                try (Scanner sc = new Scanner(linha)) {
                    sc.useDelimiter(";");

                    String descricao = sc.next();
                    double valor = Double.parseDouble(sc.next());
                    int quantidade = Integer.parseInt(sc.next());
                    String doadorEmail = sc.next();
                    Doador doador = catalogoDoadores.encontrarDoador(doadorEmail);
                    String tipoDuravelString = sc.next();
                    TipoDuravel tipoDuravel = TipoDuravel.getTipoDuravel(tipoDuravelString);

                    if (tipoDuravel == null) {
                        saidas.add("3:ERRO:tipo invalido.");
                        continue;
                    }

                    if (doador == null) {
                        saidas.add("3:ERRO:doador inexistente.");
                        continue;
                    }

                    Duravel d = new Duravel(descricao, valor, quantidade, doador, tipoDuravel);

                    cadastrarDoacoes(d);
                    saidas.add("3:" + descricao + "," + valor + "," + quantidade + "," + tipoDuravel.getNome());
                } catch (NumberFormatException | NoSuchElementException e) {
                    saidas.add("3:ERRO:formato invalido.");
                }
            }
        } catch (IOException e) {
            saidas.add("3:ERRO:formato invalido.");
        }

        return saidas;
    }

    public List<String> lerDadosEntradaDoacoesDeUmDoador(Path pathDadosEntrada) {
        List<String> saidas = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(pathDadosEntrada, Charset.defaultCharset())) {
            br.readLine();

            String nome = br.readLine();

            if (nome == null || nome.isBlank()) {
                saidas.add("7:ERRO:nenhuma doacao localizada.");
                return saidas;
            }

            List<Doacao> lista = mostrarDoacoesDeUmDoador(nome);

            if (lista.isEmpty()) {
                saidas.add("7:ERRO:nenhuma doacao localizada.");
                return saidas;
            }

            for (Doacao d : lista) {
                if (d instanceof Perecivel) {
                    Perecivel p = (Perecivel) d;
                    saidas.add("7:" + p.getDescricao() + "," + p.getValor() + "," + p.getQuantidade() + "," + p.getTipoPerecivel().getNome() + "," + p.getValidade() + "," + p.getDoador().getEmail());
                } else if (d instanceof Duravel) {
                    Duravel du = (Duravel) d;
                    saidas.add("7:" + du.getDescricao() + "," + du.getValor() + "," + du.getQuantidade() + "," + du.getTipo().getNome() + "," + du.getDoador().getEmail());
                }
            }

            return saidas;
        } catch (IOException e) {
            saidas.add("7:ERRO:nenhuma doacao localizada.");
            return saidas;
        }
    }

    public List<String> lerDadosEntradaDuraveisDeUmTipo(Path pathDadosEntrada) {
        List<String> saidas = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(pathDadosEntrada, Charset.defaultCharset())) {
            br.readLine();
            br.readLine();

            String tipo = br.readLine();

            if (tipo == null || tipo.isBlank()) {
                saidas.add("8:ERRO:tipo invalido.");
                return saidas;
            }

            TipoDuravel tipoDuravel = TipoDuravel.getTipoDuravel(tipo);

            if (tipoDuravel == null) {
                saidas.add("8:ERRO:tipo invalido.");
                return saidas;
            }

            List<Duravel> lista = mostrarDoacoesDuraveisDeUmTipo(tipoDuravel);

            for (Duravel d : lista) {
                saidas.add("8:" + d.getDescricao() + "," + d.getValor() + "," + d.getQuantidade() + "," + d.getTipo().getNome() + "," + d.getDoador().getNome() + "," + d.getDoador().getEmail());
            }

            return saidas;
        } catch (IOException e) {
            saidas.add("8:ERRO:tipo invalido.");
            return saidas;
        }
    }

    public String lerDadosEntradaPerecivelMaiorQuantidade(Path pathDadosEntrada) {
        try (BufferedReader br = Files.newBufferedReader(pathDadosEntrada, Charset.defaultCharset())) {
            br.readLine();
            br.readLine();
            br.readLine();

            String tipo = br.readLine();

            if (tipo == null || tipo.isBlank()) {
                return "9:ERRO:tipo invalido.";
            }

            TipoPerecivel tipoPerecivel = TipoPerecivel.getTipoPerecivel(tipo);

            if (tipoPerecivel == null) {
                return "9:ERRO:tipo invalido.";
            }

            Perecivel p = mostrarDoacaoComMaiorQuantidade(tipoPerecivel);

            if (p == null) {
                return "9:ERRO:nenhuma doacao localizada.";
            }

            return "9:" + p.getDescricao() + "," + p.getValor() + "," + p.getQuantidade() + "," + p.getTipoPerecivel().getNome() + "," + p.getValidade() + "," + p.getDoador().getNome() + "," + p.getDoador().getEmail();
        } catch (IOException e) {
            return "9:ERRO:tipo invalido.";
        }
    }

    public boolean cadastrarDoacoes(Doacao adicionada) {
        doacoes.add(adicionada);
        return true;
    }

    public List<Doacao> listarTodasAsDoacoes() {
        return new ArrayList<>(doacoes);
    }

    public int quantDoacoesPorUmDoador(String email) {
        int cont = 0;

        for (Doacao d : doacoes) {
            if (email.equals(d.getDoador().getEmail())) {
                cont++;
            }
        }

        return cont;
    }

    public List<Doacao> mostrarDoacoesDeUmDoador(String nome) {
        List<Doacao> aux = new ArrayList<>();

        for (Doacao d : doacoes) {
            if (nome.equals(d.getDoador().getNome())) {
                aux.add(d);
            }
        }

        return aux;
    }

    public List<Duravel> mostrarDoacoesDuraveisDeUmTipo(TipoDuravel tipo) {
        List<Duravel> listaDuravel = mostrarDoacoesDuraveis();
        List<Duravel> listaDuravelTipo = new ArrayList<>();

        for (Duravel d : listaDuravel) {
            if (d.getTipo() == tipo) {
                listaDuravelTipo.add(d);
            }
        }

        return listaDuravelTipo;
    }

    public List<Duravel> mostrarDoacoesDuraveis() {
        List<Duravel> aux = new ArrayList<>();

        for (Doacao d : doacoes) {
            if (d instanceof Duravel) {
                aux.add((Duravel) d);
            }
        }

        return aux;
    }

    public List<Perecivel> mostrarDoacoesPereciveisDeUmTipo(TipoPerecivel tipo) {
        List<Perecivel> listaPerecivel = mostrarDoacoesPereciveis();
        List<Perecivel> listaPerecivelTipo = new ArrayList<>();

        for (Perecivel d : listaPerecivel) {
            if (d.getTipoPerecivel() == tipo) {
                listaPerecivelTipo.add(d);
            }
        }

        return listaPerecivelTipo;
    }

    public List<Perecivel> mostrarDoacoesPereciveis() {
        List<Perecivel> aux = new ArrayList<>();

        for (Doacao d : doacoes) {
            if (d instanceof Perecivel) {
                aux.add((Perecivel) d);
            }
        }

        return aux;
    }

    public Perecivel mostrarDoacaoComMaiorQuantidade(TipoPerecivel tipo) {
        List<Perecivel> listaPerecivelTipo = mostrarDoacoesPereciveisDeUmTipo(tipo);

        if (listaPerecivelTipo.isEmpty()) {
            return null;
        }

        Perecivel maiorQuantidade = listaPerecivelTipo.get(0);

        for (Perecivel p : listaPerecivelTipo) {
            if (maiorQuantidade.getQuantidade() < p.getQuantidade()) {
                maiorQuantidade = p;
            }
        }

        return maiorQuantidade;
    }

    public Object[] mostrarDoadorComMaiorSomatorioDeValoresDoados(List<Doador> doadores) {
        if (doadores.isEmpty()) {
            return null;
        }

        int quantDoadores = doadores.size();
        int indiceMaiorDoador = 0;
        double maiorMontante = 0;

        for (int i = 0; i < quantDoadores; i++) {
            Doador doador = doadores.get(i);
            List<Doacao> doacoesDoDoador = mostrarDoacoesDeUmDoador(doador.getNome());

            double montanteDoDoador = 0;

            for (Doacao d : doacoesDoDoador) {
                montanteDoDoador += d.getValor();
            }

            if (montanteDoDoador > maiorMontante) {
                maiorMontante = montanteDoDoador;
                indiceMaiorDoador = i;
            }
        }

        return new Object[]{ doadores.get(indiceMaiorDoador), maiorMontante };
    }
}
