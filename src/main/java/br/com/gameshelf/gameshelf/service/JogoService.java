
package br.com.gameshelf.gameshelf.service;

import br.com.gameshelf.gameshelf.model.Jogo;
import br.com.gameshelf.gameshelf.repository.JogoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class JogoService {

    private final JogoRepository repository;

    public JogoService(JogoRepository repository) {
        this.repository = repository;
    }

    public Jogo salvar(Jogo jogo) {
        return repository.save(jogo);
    }

    public List<Jogo> listarTodos() {
        return repository.findAll();
    }

    public Jogo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Jogo não encontrado com ID: " + id
                ));
    }


    public Jogo atualizar(Long id, Jogo dados) {
        Jogo jogo = buscarPorId(id);

        jogo.setTitulo(dados.getTitulo());
        jogo.setPlataforma(dados.getPlataforma());
        jogo.setGenero(dados.getGenero());
        jogo.setAnoLancamento(dados.getAnoLancamento());
        jogo.setZerado(dados.getZerado());

        return repository.save(jogo);
    }

    public void excluir(Long id) {
        Jogo jogo = buscarPorId(id);
        repository.delete(jogo);
    }
}
