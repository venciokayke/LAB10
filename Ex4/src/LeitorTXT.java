public class LeitorTXT implements LeitorArquivo{

    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lorem ipsum dolor sit amet, consectetur adipiscing elit.");
    }

    @Override
    public String getFormato() {
        return "TXT";
    }
}
