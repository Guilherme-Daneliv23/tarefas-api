package dw.tarefas_api.control;

//Faz os imports do java.util
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//Imports do springframework para injeção de dependências, respostas de requisições e anotações do spring para o MVC
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//Importa tanto o modelo e o repositório para serem usados nas requisições
import dw.tarefas_api.model.Tarefa;
import dw.tarefas_api.repository.TarefaRepository;
import jakarta.validation.Valid;

@RestController
public class TarefaController {
    
    //Faz a injeção do repositório
    @Autowired
    TarefaRepository rep;

    //Implementamos try/catch em todas as rotas, deferente do exemplo fornecido, com o intuíto de deixar a API mais completa

    //POST / : criar um artigo novo
    @PostMapping("/")
    //Aqui são implementadas as validações usando a anotação @Valid
    public ResponseEntity<Tarefa> createTarefa(@Valid @RequestBody Tarefa tr)  {
        try {
            Tarefa novaTr = rep.save(new Tarefa(tr.getDescricao(), tr.getPrioridade()));

            return new ResponseEntity<>(novaTr, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //GET / : listar todas as tarefas existentes
    @GetMapping("/")
    public ResponseEntity<List<Tarefa>> getAllTarefas(@RequestParam(required = false) String descricao) {
        try {
            List<Tarefa> ltr = new ArrayList<Tarefa>();

            if(descricao == null) {
                rep.findAll().forEach(ltr::add);
            } else{
                rep.findByDescricaoContaining(descricao).forEach(ltr::add);
            }

            if(ltr.isEmpty())    {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(ltr, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //GET /:id : listar uma tarefa baseando-se no id
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> getTarefaById(@PathVariable("id") long id)    {   
        try {
            Optional<Tarefa> tr = rep.findById(id);

            if(tr.isPresent())    {
                return new ResponseEntity<>(tr.get(), HttpStatus.OK);
            } else  {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
    }

    //PUT /:id : atualizar uma tarefa dado um id
    @PutMapping("/{id}")
    //Aqui são implementadas as validações usando a anotação @Valid
    public ResponseEntity<Tarefa> updateTarefa(@Valid @RequestBody Tarefa tr, @PathVariable("id") long id) {
        try {
            Optional<Tarefa> data = rep.findById(id);

            if(data.isPresent())   {
                Tarefa oldTarefa = data.get();
                oldTarefa.setDescricao(tr.getDescricao());
                oldTarefa.setConcluida(tr.isConcluida());
                oldTarefa.setPrioridade(tr.getPrioridade());
                //Aqui não salvamos a alteração no banco no ResponseEntity, mas sim em uma variável para deixar o código mais intuitivo.
                Tarefa updated = rep.save(oldTarefa);
                return new ResponseEntity<>(updated, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
    }

    //DELETE /:id : deleta uma tarefa dado um id
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteTarefa(@PathVariable("id") long id) {
        try {

            //Primeiro nós buscamos para ver se realmente existe o que deletar, se não existir tem um tratamento específico para isso
            Optional<Tarefa> data = rep.findById(id);

            if(data.isPresent())    {
                rep.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }  

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //GET /pendentes: busca por tarefas não concluidas
    @GetMapping("/pendentes")
    public ResponseEntity<List<Tarefa>> getAllTarefasPendentes()  {
        try {
            List<Tarefa> ltr = new ArrayList<Tarefa>();

            rep.findByConcluida(false).forEach(ltr::add);

            if(ltr.isEmpty())   {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(ltr, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //PATCH: /:id/concluir: altera uma tarefa como concluida baseado em um id
    @PatchMapping("/{id}/concluir")
    public ResponseEntity<Tarefa> updateTarefaConcluida(@PathVariable("id") long id)  {
        try {
            Optional<Tarefa> data = rep.findById(id);

            if(data.isPresent())  {
                Tarefa oldTarefa = data.get();
                oldTarefa.setConcluida(true);
                //Aqui não salvamos a alteração no banco no ResponseEntity, mas sim em uma variável para deixar o código mais intuitivo.
                Tarefa updated = rep.save(oldTarefa);
                return new ResponseEntity<>(updated, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
