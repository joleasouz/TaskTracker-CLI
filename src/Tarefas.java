import java.util.Scanner;

public class Tarefas {
    static Scanner scanner = new Scanner(System.in);

    private String ID;
    private String descricao;
    private String criadoEm;
    private String atualizadoEm;
    private String status;

    public Tarefas(String descricao, String status){
        this.descricao = descricao;
        this.status = status;
    };

};