public class LeitorCSV implements LeitorArquivo{

    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Simulando colunas: Nome, Idade, Cidade");
        System.out.println("Simulando linha 1: João, 30, São Paulo");
        System.out.println("Simulando linha 2: Maria, 25, Rio de Janeiro");
    }

    @Override
    public String getFormato() {
        return "CSV";
    }

}
