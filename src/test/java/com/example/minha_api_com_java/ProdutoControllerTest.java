package com.example.minha_api_com_java;

import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import org.springframework.test.context.bean.override.mockito.MockitoBean;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProdutoController.class)
public class ProdutoControllerTest {

    @Autowired 
    private MockMvc mockMvc;

   @MockitoBean
    private ProdutoService produtoService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void quandoCriarProduto_deveRetornarStatusCreatedEProduto() throws Exception {
        
        //nome, preco
        Produto produtoNovo = new Produto("teclado Mecânico",450.0);
        //id, nome, preco
        Produto produtoSalvo = new Produto(1L,"teclado Mecânico",450.0);
        //type
        when(produtoService.criarProduto(any(Produto.class))).thenReturn(produtoSalvo);

        mockMvc.perform(
            post("/produtos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(produtoNovo))
        )
        .andExpect(status().isOk())

        .andExpect(jsonPath("$.id").value(1L))
        .andExpect(jsonPath("$.nome").value("teclado Mecânico"));
    }
}
