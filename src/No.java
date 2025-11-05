public class No {
        int valor;
        No esquerda;
        No direita;

        /**
         * Construtor para criar um novo nó com um valor específico.
         * @param valor O valor inteiro a ser armazenado no nó.
         */
        public No(int valor) {
            this.valor = valor;
            this.esquerda = null;
            this.direita = null;
        }
    }

