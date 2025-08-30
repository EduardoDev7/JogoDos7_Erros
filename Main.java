import javax.swing.*;

public class Main {
    public static void main(String[] args){
        JFrame tela = new JFrame("Telinha");
        TelaInicial t = new TelaInicial(tela);
        t.iniciar();
    }
}
