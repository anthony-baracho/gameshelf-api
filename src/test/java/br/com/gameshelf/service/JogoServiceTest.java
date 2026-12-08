
package br.com.gameshelf.service;

import br.com.gameshelf.gameshelf.model.Jogo;
import br.com.gameshelf.gameshelf.repository.JogoRepository;
import br.com.gameshelf.gameshelf.service.JogoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JogoServiceTest {

    @Mock
    private JogoRepository repository;

    @InjectMocks
    private JogoService service;

    @Test
    void deveSalvarJogoComSucesso() {
        Jogo jogo = new Jogo();
        jogo.setTitulo("God of War");
        jogo.setPlataforma("PlayStation 5");

        when(repository.save(jogo)).thenReturn(jogo);

        Jogo resultado = service.salvar(jogo);

        assertNotNull(resultado);
        assertEquals("God of War", resultado.getTitulo());
        verify(repository).save(jogo);
    }

    @Test
    void deveListarTodosOsJogos() {
        when(repository.findAll()).thenReturn(List.of(new Jogo()));

        List<Jogo> resultado = service.listarTodos();

        assertEquals(1, resultado.size());
        verify(repository).findAll();
    }

    @Test
    void deveLancarErroQuandoJogoNaoForEncontrado() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException erro = assertThrows(
                ResponseStatusException.class,
                () -> service.buscarPorId(99L)
        );

        assertEquals(HttpStatus.NOT_FOUND, erro.getStatusCode());
        verify(repository).findById(99L);
    }

    @Test
    void deveLancarErroAoExcluirJogoInexistente() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                ResponseStatusException.class,
                () -> service.excluir(99L)
        );

        verify(repository, never()).delete(any(Jogo.class));
    }
}
