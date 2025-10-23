package com.exemplo.livraria.service;


import com.exemplo.livraria.model.Livro;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;
@Service


public class LivroService {

    private final List<Livro> listaLivros = new ArrayList<>();

    private final AtomicInteger nextId = new AtomicInteger(1);

    public Livro cadastrar(Livro novoLivro) {
        novoLivro.setId(nextId.getAndIncrement());
        listaLivros.add(novoLivro);
        return novoLivro;
    }

    public List<Livro> listarTodos() {
        return listaLivros;
    }

    public Livro consultarPorId(int id) {
        return listaLivros.stream()
                .filter(l -> l.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Livro atualizar(int id, Livro livroAtualizado) {
        Livro livroExistente = consultarPorId(id);

        if (livroExistente != null) {
            livroExistente.setTitulo(livroAtualizado.getTitulo());
            livroExistente.setAutor(livroAtualizado.getAutor());

            return livroExistente;
        }
        return null;
    }

    public boolean remover(int id) {
        return listaLivros.removeIf(l -> l.getId() == id);
    }
}
