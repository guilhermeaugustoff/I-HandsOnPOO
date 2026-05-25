import java.util.*;

public class SistemaCompleto {

    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Lista de Compras (ArrayList)");
            System.out.println("2 - Média de Notas");
            System.out.println("3 - HashSet (Sem Repetição)");
            System.out.println("4 - HashMap (Alunos)");
            System.out.println("5 - Fila (Queue)");
            System.out.println("6 - Sistema de Livros");
            System.out.println("7 - Sistema de Pedidos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = entrada.nextInt();

            switch (opcao) {
                case 1: questao1(); break;
                case 2: questao2(); break;
                case 3: questao3(); break;
                case 4: questao4(); break;
                case 5: questao5(); break;
                case 6: sistemaLivros(); break;
                case 7: sistemaPedidos(); break;
            }

        } while (opcao != 0);
    }

    // ================= QUESTÃO 1 =================
    public static void questao1() {
        ArrayList<String> lista = new ArrayList<>();

        entrada.nextLine();
        for (int i = 0; i < 5; i++) {
            System.out.print("Produto " + (i + 1) + ": ");
            lista.add(entrada.nextLine());
        }

        System.out.println("\nProdutos:");
        for (String p : lista) {
            System.out.println(p);
        }

        System.out.println("Total: " + lista.size());
    }

    // ================= QUESTÃO 2 =================
    public static void questao2() {
        ArrayList<Double> notas = new ArrayList<>();
        double soma = 0;

        for (int i = 0; i < 4; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            double n = entrada.nextDouble();
            notas.add(n);
            soma += n;
        }

        double media = soma / notas.size();

        System.out.println("Média: " + media);

        if (media >= 7)
            System.out.println("Aprovados!");
        else
            System.out.println("Reprovados!");
    }

    // ================= QUESTÃO 3 =================
    public static void questao3() {
        HashSet<String> alunos = new HashSet<>();

        entrada.nextLine();
        System.out.println("Digite nomes (digite 'fim' para parar):");

        while (true) {
            String nome = entrada.nextLine();
            if (nome.equalsIgnoreCase("fim")) break;
            alunos.add(nome);
        }

        System.out.println("Lista sem repetição:");
        for (String a : alunos) {
            System.out.println(a);
        }

        System.out.println("Total: " + alunos.size());
    }

    // ================= QUESTÃO 4 =================
    public static void questao4() {
        HashMap<Integer, String> alunos = new HashMap<>();
        int op;

        do {
            System.out.println("\n1-Cadastrar 2-Buscar 3-Remover 4-Listar 0-Sair");
            op = entrada.nextInt();

            switch (op) {
                case 1:
                    System.out.print("Matrícula: ");
                    int mat = entrada.nextInt();
                    entrada.nextLine();
                    System.out.print("Nome: ");
                    alunos.put(mat, entrada.nextLine());
                    break;

                case 2:
                    System.out.print("Matrícula: ");
                    mat = entrada.nextInt();
                    System.out.println(alunos.get(mat));
                    break;

                case 3:
                    System.out.print("Matrícula: ");
                    mat = entrada.nextInt();
                    alunos.remove(mat);
                    break;

                case 4:
                    System.out.println(alunos);
                    break;
            }

        } while (op != 0);
    }

    // ================= QUESTÃO 5 =================
    public static void questao5() {
        Queue<String> fila = new LinkedList<>();

        entrada.nextLine();
        for (int i = 0; i < 5; i++) {
            System.out.print("Cliente: ");
            fila.add(entrada.nextLine());
        }

        System.out.println("Próximo: " + fila.peek());

        fila.poll();
        fila.poll();

        System.out.println("Fila atual:");
        System.out.println(fila);
    }

    // ================= QUESTÃO 6 =================
    static class Livro {
        int codigo;
        String titulo;
        String autor;
        boolean disponivel = true;
    }

    public static void sistemaLivros() {
        ArrayList<Livro> livros = new ArrayList<>();
        int op;

        do {
            System.out.println("\n1-Cadastrar 2-Listar 3-Emprestar 4-Devolver 0-Sair");
            op = entrada.nextInt();

            switch (op) {
                case 1:
                    Livro l = new Livro();
                    System.out.print("Código: ");
                    l.codigo = entrada.nextInt();
                    entrada.nextLine();
                    System.out.print("Título: ");
                    l.titulo = entrada.nextLine();
                    System.out.print("Autor: ");
                    l.autor = entrada.nextLine();
                    livros.add(l);
                    break;

                case 2:
                    for (Livro livro : livros) {
                        System.out.println(livro.codigo + " - " + livro.titulo +
                                " (" + (livro.disponivel ? "Disponível" : "Emprestado") + ")");
                    }
                    break;

                case 3:
                    System.out.print("Código: ");
                    int c = entrada.nextInt();
                    for (Livro livro : livros) {
                        if (livro.codigo == c && livro.disponivel) {
                            livro.disponivel = false;
                            System.out.println("Emprestado!");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Código: ");
                    c = entrada.nextInt();
                    for (Livro livro : livros) {
                        if (livro.codigo == c) {
                            livro.disponivel = true;
                            System.out.println("Devolvido!");
                        }
                    }
                    break;
            }

        } while (op != 0);
    }

    // ================= QUESTÃO 7 =================
    static class Pedido {
        int numero;
        String cliente;
        String item;
        double valor;
        String status = "PENDENTE";
    }

    public static void sistemaPedidos() {
        HashMap<Integer, Pedido> pedidos = new HashMap<>();
        int op;

        do {
            System.out.println("\n1-Cadastrar 2-Listar 3-Atualizar 4-Buscar 5-Total 0-Sair");
            op = entrada.nextInt();

            switch (op) {
                case 1:
                    Pedido p = new Pedido();
                    System.out.print("Número: ");
                    p.numero = entrada.nextInt();
                    entrada.nextLine();
                    System.out.print("Cliente: ");
                    p.cliente = entrada.nextLine();
                    System.out.print("Item: ");
                    p.item = entrada.nextLine();
                    System.out.print("Valor: ");
                    p.valor = entrada.nextDouble();
                    pedidos.put(p.numero, p);
                    break;

                case 2:
                    for (Pedido ped : pedidos.values()) {
                        System.out.println(ped.numero + " - " + ped.cliente + " - " + ped.status);
                    }
                    break;

                case 3:
                    System.out.print("Número: ");
                    int n = entrada.nextInt();
                    entrada.nextLine();
                    if (pedidos.containsKey(n)) {
                        System.out.print("Novo status: ");
                        pedidos.get(n).status = entrada.nextLine();
                    }
                    break;

                case 4:
                    System.out.print("Número: ");
                    n = entrada.nextInt();
                    System.out.println(pedidos.get(n));
                    break;

                case 5:
                    double total = 0;
                    for (Pedido ped : pedidos.values()) {
                        total += ped.valor;
                    }
                    System.out.println("Total: " + total);
                    break;
            }

        } while (op != 0);
    }
}