public class MainElevador {

    public static void main(String[] args) {
        System.out.println("Elevador");

        Elevador elevador = new Elevador(0, 10);

        elevador.mostrarAndarAtual();
        elevador.indicarStatusPorta();

        System.out.println("Elevador subindo");
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.mostrarAndarAtual();

        System.out.println("Abrindo porta");
        elevador.abrirPorta();
        elevador.indicarStatusPorta();
        elevador.subir(); // deve exibir erro

        System.out.println("Fechando porta. Elevador descendo");
        elevador.fecharPorta();
        elevador.descer();
        elevador.descer();
        elevador.mostrarAndarAtual();

        System.out.println("Térreo");
        elevador.descer();
        elevador.descer();
        elevador.descer();

        System.out.println("Cobertura");
        for (int i = 0; i < 10; i++) {
            elevador.subir();
        }
        elevador.subir(); //

        System.out.println("Status final");
        elevador.mostrarAndarAtual();
        elevador.indicarStatusPorta();
    }
}