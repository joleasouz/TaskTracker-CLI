import java.util.Scanner;
import java.util.ArrayList;

public class App {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Tarefas> listTarefa = new ArrayList<Tarefas>();

    public static void main(String[] args) throws Exception {
        boolean rodando = true;

        while(rodando == true){
            System.out.println("Bem-Vindos a este programa de lista de afazeres !\n");
            System.out.println(" ──────── MENU ───────── ");
            System.out.println("""
                                    = 1 - Criar Tarefa     
                                    = 2 - Editar Tarefa  
                                    = 3 - Deletar Tarefa  
                                    = 4 - Definir progresso na Tarefa    
                                    = 5 - Listar Tarefa   
                                    = 0 - Sair              """);

            System.out.println("  = Escolha uma opção:     ");
            String opcao = scanner.nextLine().trim();
                switch (opcao) {
                    case "1":
                        criarTarefa();
                        Gerenciamento.salvar(listTarefa);
                        System.out.println("Tarefa criada !");
                        break;
                    case "2":
                        editarTarefa();
                        break;
                    case "3":
                        deletarTarefa();
                        break;
                    case "4":
                        progressoTarefa();
                        break;
                    case "5":
                        listarTarefa();
                        break;
                    case "0":
                        System.out.println("Até a próxima!");
                        rodando = false;
                        break;
                    default:
                        System.out.println("Opção Inválida");
                        break;
                }
        
        }
    }

public static void criarTarefa(){
    System.out.println("Titulo: ");
    String descricao = scanner.nextLine();

    System.out.println("Progresso: \n"+
            "= 1 - Feito\n"+
            "= 2 - Em Progresso\n"+
            "= 3 - A Fazer\n");
    String status = scanner.nextLine();

        switch(status){
            case "1":
                status = "Feito";
                break; 
            case "2":
                status = "Em Progresso";
                break;
            case "3":
                status = "A Fazer";
                break;
        };

    Tarefas tarefa = new Tarefas(descricao, status); 
    listTarefa.add(tarefa);
};

public static void editarTarefa(){
    System.out.println("tarefa editada ó");
};

public static void deletarTarefa(){
    System.out.println("tarefa criada ó");
};

public static void progressoTarefa(){
    System.out.println("tarefa criada ó");
};

public static void listarTarefa(){
    System.out.println("tarefa criada ó");
};
}
