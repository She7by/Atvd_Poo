import java.util.ArrayList;
import java.util.List;

// --------------------------------------------------------
// CLASSE DE DOMÍNIO
// --------------------------------------------------------
class Chamado {
    private int id;
    private String descricao;
    private String status;

    public Chamado(int id, String descricao) {
        this.id = id;
        this.descricao = descricao;
        this.status = "Aberto";
    }

    public int getId() { return id; }
    public String getDescricao() { return descricao; }
    public String getStatus() { return status; }
    
    @Override
    public String toString() {
        return "Chamado #" + id + " | Status: " + status + " | Desc: " + descricao;
    }
}

// --------------------------------------------------------
// CLASSE CONTROLADORA (APLICAÇÃO DOS PADRÕES GRASP)
// --------------------------------------------------------
/* * PADRÃO 1: CONTROLLER (Controlador)
 * Onde foi aplicado: Na classe SistemaChamadosController.
 * Justificativa: De acordo com o GRASP, o Controller é responsável por receber e 
 * lidar com os eventos do sistema vindos da interface do usuário (ou de uma API/Bot).
 * Ao invés da interface instanciar regras de negócio diretamente, ela delega para 
 * este Controlador. Isso garante Alta Coesão (a classe só cuida do fluxo da operação) 
 * e Baixo Acoplamento (a interface não precisa conhecer as classes internas do domínio).
 */
class SistemaChamadosController {
    
    // O Controlador agrega os objetos instanciados.
    private List<Chamado> bancoDeChamados;
    private int contadorId;

    public SistemaChamadosController() {
        this.bancoDeChamados = new ArrayList<>();
        this.contadorId = 1;
    }

    /* * PADRÃO 2: CREATOR (Criador)
     * Onde foi aplicado: No método abrirNovoChamado().
     * Justificativa: O princípio Creator determina quem deve ser responsável por 
     * criar uma nova instância de uma classe. Uma das regras do Creator diz que 
     * a classe B deve criar a classe A se "B contém ou agrega A" ou "B registra A".
     * Como SistemaChamadosController possui uma lista (agrega/registra) de Chamados, 
     * ele é o candidato ideal (segundo o GRASP) para instanciar o novo Chamado.
     */
    public void abrirNovoChamado(String descricaoRequisicao) {
        // Aplicação do Creator: O Controller cria a instância de Chamado
        Chamado novoChamado = new Chamado(contadorId++, descricaoRequisicao);
        
        // O Controller registra o objeto recém-criado
        bancoDeChamados.add(novoChamado);
        System.out.println("[SISTEMA] Novo chamado aberto com sucesso: Ticket #" + novoChamado.getId());
    }

    public void listarTodosChamados() {
        System.out.println("\n--- Lista de Chamados Ativos ---");
        for (Chamado c : bancoDeChamados) {
            System.out.println(c.toString());
        }
        System.out.println("--------------------------------\n");
    }
}

// --------------------------------------------------------
// CLASSE PRINCIPAL (SIMULAÇÃO DA INTERFACE/USUÁRIO)
// --------------------------------------------------------
public class Main {
    public static void main(String[] args) {
        // A interface do usuário interage APENAS com o Controller.
        // Isso isola a complexidade do sistema (Low Coupling).
        SistemaChamadosController controlador = new SistemaChamadosController();

        // Simulando a entrada de requisições de clientes
        controlador.abrirNovoChamado("Verificar falha na integração do Telegram");
        controlador.abrirNovoChamado("Acessar os manuais do ar condicionado para manutenção");

        // Exibindo o estado do sistema
        controlador.listarTodosChamados();
    }
}
