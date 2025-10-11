package dw.tarefas_api.model;

//Import das anotações do jakarta para o JPA
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//Importa da biibioteca de validação dos dados
import jakarta.validation.constraints.*;

@Entity
@Table(name = "tarefa")
public class Tarefa {

    //Criação do identificador da tabela
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    //Criação da coluna que serve para descrever a tarefa a ser realizada
    //Define que a descrição não pode ser vazia (aplicação da validação solicitada no trabalho)
    @NotBlank(message = "A descrição não pode estar vazia")
    @Column(length = 100, nullable = false)
    private String descricao;

    //Serve para indicar se a tarefa já foi concluida ou não
    @Column(columnDefinition = "BOOLEAN DEFAULT FALSE")
    private boolean concluida = false;

    //Número que representa a prioridade da tarefa
    //Define os valores máximo e mínimo de prioridade (aplicação da validação solicitada)
    @Min(value = 1, message = "A prioridade mínima é 1")
    @Max(value = 5, message = "A prioridade máxima é 5")
    @Column(nullable = false)
    private int prioridade;

    //Construtor padrão
    public Tarefa() {

    }

    //Construtor com os parâmetros
    //Não foi colocado os três parâmetros no construtor, porque o atributo concluída tem valor de início padrão e não é solicitado no POST e o PUT não usa esse construtor mas sim o padrão
    public Tarefa(String descricao, int prioridade) {
        this.descricao = descricao;
        this.prioridade = prioridade;
    }

    //Métodos Getters
    public long getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public int getPrioridade() {
        return prioridade;
    }

    //Métodos Setters
    public void setId(long id) {
        this.id = id;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    public void setPrioridade(int prioridade) {
        this.prioridade = prioridade;
    }

    //toString para exibição
    @Override
    public String toString() {
        return "Tarefa [id=" + id + ", descricao=" + descricao + ", concluida=" + concluida + ", prioridade="
                + prioridade + "]";
    }
    
}
