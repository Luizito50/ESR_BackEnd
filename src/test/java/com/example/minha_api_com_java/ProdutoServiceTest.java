package com.example.minha_api_com_java;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith (MockitoExtension.class)
public class ProdutoServiceTest {

    @Mock 
    private ProdutoRepository produtoRepository;

    @InjectMocks 
    private ProdutoService produtoService;

    @Test 
    void quandoCriarProduto_deveRetornarProdutoSalvo() {
        //nome, preco
        Produto produtoNovo = new Produto("Cadeira",150.0);
        //id, nome, preco
        Produto produtoSalvo = new Produto(1L,"Cadeira",450.0);
        //type
        when(produtoRepository.save(produtoNovo)).thenReturn(produtoSalvo);

        Produto resultado = produtoService.criarProduto(produtoNovo);

         assertNotNull(resultado.getId());
         assertEquals("Cadeira", resultado.getNome());
    }

}
