import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Gerenciador gerenciador = new Gerenciador();

        int opcao;

        do{
            System.out.println("\n1 - Adicionar");
            System.out.println("2 - Listar");
            System.out.println("3 - Concluir");
            System.out.println("4 - Remover");
            System.out.println("0 - Sair");
            
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){
                case 1:
                    System.out.println("Descrição: ");
                    String desc = sc.nextLine();
                    gerenciador.adicionarTarefa(desc);
                    break;

                case 2:
                    gerenciador.listaTarefas();
                    break;

                case 3:
                    System.out.println("Índice: ");
                    int i = sc.nextInt();
                    gerenciador.concluirTarefa(i);
                    break;

                case 4:
                    System.out.println("Índice: ");
                    int r = sc.nextInt();
                    gerenciador.removerTarefa(r);
                    break;
            }
        } while (opcao != 0);
        sc.close();
    }
}