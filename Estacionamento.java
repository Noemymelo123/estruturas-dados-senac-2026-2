public class Estacionamento {

    private String[] placas;
    private int topo;

    public Estacionamento(int capacidade) {
        placas = new String[capacidade];
        topo = -1;
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public boolean estaCheia() {
        return topo == placas.length - 1;
    }

    public void estacionar(String placa) {
        if (estaCheia()) {
            System.out.println("Estacionamento cheio!");
            return;
        }

        topo++;
        placas[topo] = placa;

        System.out.println("Carro " + placa + " Estacionado.");

    }

    public void sair() {
        if (estaVazia()) {
            System.out.println("Estacionamento vazio!");
            return;
        }

        String placaRemovida = placas[topo];
        placas[topo] = null;
        topo--;

        System.out.println("Carro " + placaRemovida + " saiu do estacionamento.");
    }

    public void exibir() {

        if (estaVazia()) {
            System.out.println("Nenhum carro está estacionado.");
            return;
        }

        System.out.println("==CARROS ESTACIONADOS==");

        for (int i = topo; i >= 0; i--) {

            System.out.println(placas[i]);

        }
    }

    public void vagasDisponiveis() {
        int vagasLivres = placas.length - (topo + 1);

        System.out.println("Vagas disponíveis: " + vagasLivres);
    }
}

