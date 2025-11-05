import java.util.Arrays;
public class Principal {
    public static void main(String[] args) {
// Prova de Estruturas de Dados (BST)
// RA: 2402932

                ArvoreBinariaDeBusca bst = new ArvoreBinariaDeBusca();

                // -----------------------------------------------------------------
                // RA: 2402932
                // Sequência de Inserção: 2, 4, 0, 2, 9, 3, 2
                // -----------------------------------------------------------------
                int[] sequenciaRA = { 2, 4, 0, 2, 9, 3, 2 };

                // -----------------------------------------------------------------
                // LÓGICA DE FILTRAGEM:
                // Ignora apenas se o número for igual ao *anterior imediato*.
                // -----------------------------------------------------------------
                Integer ultimoNumeroProcessado = null; // Usar Integer para permitir 'null'

                System.out.println("Construindo BST com a sequência: " + Arrays.toString(sequenciaRA));
                System.out.print("Processando: ");

                for (int digito : sequenciaRA) {
                    // Verifica a regra do duplicado sequencial
                    if (ultimoNumeroProcessado != null && digito == ultimoNumeroProcessado) {
                        System.out.print("[" + digito + " ignorado] ");
                    } else {
                        System.out.print(digito + " ");
                        bst.inserir(digito); // Insere na árvore
                    }
                    ultimoNumeroProcessado = digito; // Atualiza o último número visto
                }

                System.out.println("\nÁrvore construída.");

                // 3. Exiba os elementos em ordem crescente (Percurso Em Ordem)
                bst.percorrerEmOrdem();

                // 4. Exiba as características da árvore (Raiz, Folhas, Altura)
                bst.exibirCaracteristicas();

                // 5. Mostrar a estrutura visual (simplificada)
                System.out.println("\n--- Estrutura Final da Árvore ---");
                System.out.println("             (2) <-- Raiz");
                System.out.println("            /   \\");
                System.out.println("           (0)   (4)");
                System.out.println("                / \\");
                System.out.println("               (2) (9)");
                System.out.println("                   /");
                System.out.println("                (3)");
                System.out.println("                /");
                System.out.println("              (2)");
            }
        }