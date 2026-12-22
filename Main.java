public class Main {
    public static void main(String[] args) {
        ContaBanco cb = new ContaBanco();
        cb.abrirConta("CP");
        cb.setNumConta(1234);
        cb.setDono("Alexandre");
        cb.depositar(1152f);
        cb.sacar(0.50f);
        cb.estadoAtual();
    }
}
