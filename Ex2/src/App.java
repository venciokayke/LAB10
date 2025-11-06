public class App {
    public static void main(String[] args){
        Computador pc = new Computador();

        Teclado teclado = new Teclado();
        Mouse mouse = new Mouse();
        Impressora impressora = new Impressora();

        pc.conectarDispositivo(teclado);
        pc.desconectarDispositivo(teclado);
        
        pc.conectarDispositivo(mouse);
        pc.desconectarDispositivo(mouse);
        
        pc.conectarDispositivo(impressora);
        pc.desconectarDispositivo(impressora);

    }
}
