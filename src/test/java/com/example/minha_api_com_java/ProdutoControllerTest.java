package com.example.minha_api_com_java;

import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ProdutoController.class)
public class ProdutoControllerTest {

    @Autowired 
    private MockMvc mockMvc;

    @MockBean 
    private ProdutoService produtoService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void quandoCriarProduto_deveRetornarStatusCreatedEProduto() throws Exception {
        
        Produto produtoNovo = new Produto(nome: "teclado Mecânico", preco: 450.0);
        
        Produto produtoSalvo = new Produto(id: 1L, nome: "teclado Mecânico", preco: 450.0);
        
        when(produtoService.criarProduto(any(Type: Produto.class))).thenReturn(produtoSalvo);

        mockMvc.perform(
            post("/produtos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(produtoNovo))
        )
        .andExpect(status().isOk())

        .andExpect(jsonPath("$.id").value(1L))
        .andExpect(jsonPath("$.nome").value("teclado Mecânico"))
    }
}
