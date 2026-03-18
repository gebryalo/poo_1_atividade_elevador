public class Elevador {
    private int andarAtual;
    private int andarMinimo;
    private int andarMaximo;
    private boolean portaAberta;

    public Elevador(int andarMinimo, int andarMaximo) {
        this.andarMinimo = andarMinimo;
        this.andarMaximo = andarMaximo;
        this.andarAtual = andarMinimo;
        this.portaAberta = false;
    }

    public void subir() {
        if (portaAberta) {
            System.out.println("Feche a porta para subir!");
            return;
        }
        if (andarAtual >= andarMaximo) {
            System.out.println("Já está no último andar (" + andarMaximo + ")!");
            return;
        }
        andarAtual++;
        System.out.println("Subindo... Andar atual: " + andarAtual);
    }

    public void descer() {
        if (portaAberta) {
            System.out.println("Feche a porta para subir!");
            return;
        }
        if (andarAtual <= andarMinimo) {
            System.out.println("Térreo (" + andarMinimo + ")!");
            return;
        }
        andarAtual--;
        System.out.println("Descendo... Andar atual: " + andarAtual);
    }

    public void abrirPorta() {
        if (portaAberta) {
            System.out.println("A porta já está aberta.");
            return;
        }
        portaAberta = true;
        System.out.println("Porta aberta.");
    }

    public void fecharPorta() {
        if (!portaAberta) {
            System.out.println("A porta já está fechada.");
            return;
        }
        portaAberta = false;
        System.out.println("Porta fechada.");
    }

    public boolean isPortaAberta() {
        return portaAberta;
    }

    public void indicarStatusPorta() {
        System.out.println("Porta está: " + (portaAberta ? "ABERTA" : "FECHADA"));
    }

    public int getAndarAtual() {
        return andarAtual;
    }

    public void mostrarAndarAtual() {
        System.out.println("Andar atual: " + andarAtual);
    }
}