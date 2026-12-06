package com.example.minha_api_com_java;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class ProdutoRepositoryTest {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Test 
    void quandoSalvar_deveEncontrarPorId(){

        Produto produto = new Produto("Monitor",8000.0);
        Produto produtoSalvo = produtoRepository.save(produto);

        Produto produtoBuscando = produtoRepository.findById(produtoSalvo.getId()).orElse(null);

        assertNotNull(produtoSalvo.getId());

        assertNotNull(produtoBuscando);

        assertEquals(produto.getNome(), produtoBuscando.getNome());

    }

}
