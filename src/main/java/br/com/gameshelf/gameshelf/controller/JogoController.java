
package br.com.gameshelf.gameshelf.controller;

import br.com.gameshelf.gameshelf.model.Jogo;
import br.com.gameshelf.gameshelf.service.JogoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jogos")
public class JogoController {

    private final JogoService service;

    public JogoController(JogoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Jogo criar(@RequestBody Jogo jogo) {
        return service.salvar(jogo);
    }

    @GetMapping
    public List<Jogo> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Jogo buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Jogo atualizar(@PathVariable Long id,
                          @RequestBody Jogo jogo) {
        return service.atualizar(id, jogo);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
