public class ArvoreBinariaDeBusca {

    No raiz;

    public ArvoreBinariaDeBusca() {
        this.raiz = null;
    }

    /**
     * Método público para inserir um novo valor na árvore.
     */
    public void inserir(int valor) {
        this.raiz = inserirRecursivo(this.raiz, valor);
    }

    /**
     * Método auxiliar recursivo para inserir.
     * ACEITA duplicados, colocando-os à direita (se valor >= atual.valor).
     */
    private No inserirRecursivo(No atual, int valor) {
        if (atual == null) {
            return new No(valor);
        }

        // Regra: Se o novo número for menor, vá para a esquerda.
        if (valor < atual.valor) {
            atual.esquerda = inserirRecursivo(atual.esquerda, valor);
        } else {
            // Regra: Se o novo número for MAIOR OU IGUAL, vá para a direita.
            atual.direita = inserirRecursivo(atual.direita, valor);
        }

        return atual;
    }

    /**
     * Método público para iniciar o percurso Em Ordem (In-Order).
     */
    public void percorrerEmOrdem() {
        // A LINHA 40 ESTÁ CORRIGIDA AQUI:
        System.out.println("--- Percurso Em Ordem (Ordenado) ---");
        percorrerEmOrdemRecursivo(this.raiz);
        System.out.println();
    }

    /**
     * Método auxiliar recursivo para o percurso Em Ordem (Esquerda -> Raiz -> Direita).
     */
    private void percorrerEmOrdemRecursivo(No no) {
        if (no != null) {
            percorrerEmOrdemRecursivo(no.esquerda);
            System.out.print(no.valor + " ");
            percorrerEmOrdemRecursivo(no.direita);
        }
    }

    /**
     * Método para exibir as características da árvore (Raiz, Folhas, Altura).
     */
    public void exibirCaracteristicas() {
        System.out.println("\n--- Características da Árvore ---");
        if (this.raiz == null) {
            System.out.println("Árvore está vazia.");
            return;
        }

        // Raiz
        System.out.println("Raiz: " + this.raiz.valor);

        // Folhas
        System.out.print("Folhas (Nós sem filhos): ");
        encontrarFolhas(this.raiz);
        System.out.println();

        // Altura
        System.out.println("Altura da Árvore: " + calcularAltura(this.raiz));
    }

    /**
     * Método auxiliar para encontrar e imprimir as folhas.
     */
    private void encontrarFolhas(No no) {
        if (no == null) return;
        if (no.esquerda == null && no.direita == null) {
            System.out.print(no.valor + " ");
        }
        encontrarFolhas(no.esquerda);
        encontrarFolhas(no.direita);
    }

    /**
     * Método auxiliar para calcular a altura da árvore.
     */
    private int calcularAltura(No no) {
        if (no == null) {
            return -1; // Altura de uma árvore vazia
        } else {
            int alturaEsquerda = calcularAltura(no.esquerda);
            int alturaDireita = calcularAltura(no.direita);
            return Math.max(alturaEsquerda, alturaDireita) + 1;
        }
    }
}