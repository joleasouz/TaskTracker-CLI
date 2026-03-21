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

    public String getDescricao(){
        return descricao;
    };

    public String getStatus(){
        return status;
    };

    public String toString() {
    return "Usuário: " + this.descricao + " | Status: "+ this.status;  
    }

};