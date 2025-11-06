public class ProcessadorArquivos {
    public void processar(LeitorArquivo leitor, String caminho){
        System.out.println("Lendo um arquivo " + leitor.getFormato());
        leitor.lerArquivo(caminho);
        System.out.println("");
    }
}
