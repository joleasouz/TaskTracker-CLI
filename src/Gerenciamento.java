import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Gerenciamento {
    public static void salvar(ArrayList<Tarefas> listTarefa){
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("data\\tarefas.json"));
            writer.write("[\n");
            
            for(int i = 0; i < listTarefa.size(); i++){
                Tarefas t = listTarefa.get(i);
                writer.write("  {\n");
                writer.write("  \"descrição\": \""+ t.getDescricao() + "\",\n");
                writer.write("  \"status\": " + t.getStatus() + "\n");
                writer.write("  }");

                if (i < listTarefa.size() - 1) {
                writer.write(",");
                }
                writer.write("\n");
            }

            writer.write("]");
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    };
    
}
//writer.write escrever
//writer.close fechar o bglh do arquivo
//reader le
//replace() substitui o primeiro parametro (alvo) pelo segundo
//split() separa
//trim() tira espaço

/*catch (IOException e) {
            e.printStackTrace();

Exessão de input ou output, guarda na variavel e
e dps printa na linha de comando            */