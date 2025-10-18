package aplicacao;

import java.io.PrintStream;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Locale;

import dados.*;

public class ACMEDonations {
    private CatalogoDoacoes catalogoDoacoes;
    private CatalogoDoadores catalogoDoadores;
    private final String nomeArquivoSaida = "relatorio.txt";
    private final String raiz = "..";
    private final String caminhoSaida = "recursos";

    public ACMEDonations() {
        redirecionaSaida();

        catalogoDoacoes = new CatalogoDoacoes();
        catalogoDoadores = new CatalogoDoadores();
    }

    public void executar() {
        passo1();
        passo2();
        passo3();
        passo4();
        passo5();
        passo6();
        passo7();
        passo8();
        passo9();
        passo10();
    }

    private void passo1() {
        Path path = Paths.get(raiz, caminhoSaida, "doadores.csv");
        List<String> saidas = catalogoDoadores.lerArquivoDoadores(path);

        printSaidas(saidas);
    }

    private void passo2() {
        Path path = Paths.get(raiz, caminhoSaida, "doacoespereciveis.csv");
        List<String> saidas = catalogoDoacoes.lerArquivoPereciveis(path, catalogoDoadores);

        printSaidas(saidas);
    }

    private void passo3() {
        Path path = Paths.get(raiz, caminhoSaida, "doacoesduraveis.csv");
        List<String> saidas = catalogoDoacoes.lerArquivoDuraveis(path, catalogoDoadores);

        printSaidas(saidas);
    }

    private void passo4() {
        Path path = Paths.get(raiz, caminhoSaida, "dadosentrada.txt");
        String saida = catalogoDoadores.lerDadosEntradaDoador(path);

        System.out.println(saida);
    }

    private void passo5() {
        List<Doacao> listaDoacoes = catalogoDoacoes.listarTodasAsDoacoes();

        if (listaDoacoes.isEmpty()) {
            System.out.println("5:ERRO:nenhuma doacao cadastrada.");
            return;
        }

        for (Doacao d : listaDoacoes) {
            if (d instanceof Perecivel) {
                Perecivel p = (Perecivel) d;

                System.out.println("5:" + p.getDescricao() + "," + p.getValor() + "," + p.getQuantidade() + "," + p.getTipoPerecivel().getNome() + "," + p.getValidade() + "," + p.getDoador().getNome() + "," + p.getDoador().getEmail());
            } else if (d instanceof Duravel) {
                Duravel du = (Duravel) d;

                System.out.println("5:" + du.getDescricao() + "," + du.getValor() + "," + du.getQuantidade() + "," + du.getTipo().getNome() + "," + du.getDoador().getNome() + "," + du.getDoador().getEmail());
            }
        }
    }

    private void passo6() {
        List<Doador> listaDoadores = catalogoDoadores.listarTodosOsDoadores();

        if (listaDoadores.isEmpty()) {
            System.out.println("6:ERRO:nenhum doador encontrado.");
            return;
        }

        for (Doador d : listaDoadores) {
            System.out.println("6:" + d.getNome() + "," + d.getEmail() + "," + catalogoDoacoes.quantDoacoesPorUmDoador(d.getEmail()));
        }
    }

    private void passo7() {
        Path path = Paths.get(raiz, caminhoSaida, "dadosentrada.txt");
        List<String> saidas = catalogoDoacoes.lerDadosEntradaDoacoesDeUmDoador(path);

        printSaidas(saidas);
    }

    private void passo8() {
        Path path = Paths.get(raiz, caminhoSaida, "dadosentrada.txt");
        List<String> saidas = catalogoDoacoes.lerDadosEntradaDuraveisDeUmTipo(path);

        printSaidas(saidas);
    }

    
    private void passo9() {
        Path path = Paths.get(raiz, caminhoSaida, "dadosentrada.txt");
        String saida = catalogoDoacoes.lerDadosEntradaPerecivelMaiorQuantidade(path);
        
        System.out.println(saida);
    }
    
    private void passo10() {
        List<Doador> doadores = catalogoDoadores.listarTodosOsDoadores();
        
        if (doadores.isEmpty()) {
            System.out.println("10:ERRO:nenhum doador localizado.");
            return;
        }
        
        Object[] doadorEvalor = catalogoDoacoes.mostrarDoadorComMaiorSomatorioDeValoresDoados(doadores);
        
        if (doadorEvalor == null) {
            System.out.println("10:ERRO:nenhum doador localizado.");
            return;
        }
        
        Doador maiorDoador = (Doador) doadorEvalor[0];
        double montanteMaiorDoador = (double) doadorEvalor[1];
        
        DecimalFormat df = new DecimalFormat("0.00");
        
        System.out.println("10:" + maiorDoador.getNome() + "," + maiorDoador.getEmail() + "," + df.format(montanteMaiorDoador));
    }
    
    private void printSaidas(List<String> saidas){
        for(String s : saidas){
            System.out.println(s);
        }
    }

    private void redirecionaSaida() {
        try {
            Path pathArquivoSaida = Paths.get(raiz, caminhoSaida, nomeArquivoSaida);
            PrintStream streamSaida = new PrintStream(pathArquivoSaida.toFile(), Charset.forName("UTF-8"));
            
            System.setOut(streamSaida);
        } catch (Exception e) {
            System.out.println(e);
        }
        
        Locale.setDefault(Locale.ENGLISH);
    }
}
