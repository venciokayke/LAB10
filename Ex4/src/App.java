public class App {
    public static void main(String[] args) {
        ProcessadorArquivos processador = new ProcessadorArquivos();

        LeitorTXT txt = new LeitorTXT();
        LeitorCSV csv = new LeitorCSV();
        LeitorJSON json = new LeitorJSON();

        processador.processar(txt, "dados/arquivo.txt");
        processador.processar(csv, "dados/arquivo.csv");
        processador.processar(json, "dados/arquivo.json");
    }
}
