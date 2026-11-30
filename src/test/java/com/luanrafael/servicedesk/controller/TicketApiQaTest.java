package com.luanrafael.servicedesk.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Testes do contrato HTTP via MockMvc. Sem rede externa ou banco de dados.
 */
@SpringBootTest
@AutoConfigureMockMvc
class TicketApiQaTest {
    @Autowired
    private MockMvc mockMvc;

    private ResultActions submit(String json) throws Exception {
        return mockMvc.perform(post("/tickets").contentType(MediaType.APPLICATION_JSON).content(json));
    }

    @Test
    @DisplayName("QA-API-01: POST valido retorna 201 e corpo esperado")
    void returns201ForValidRequest() throws Exception {
        submit("{\"title\":\"Falha no portal\",\"description\":\"Tela nao carrega\"}")
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.title").value("Falha no portal"))
            .andExpect(jsonPath("$.description").value("Tela nao carrega"))
            .andExpect(jsonPath("$.status").value("WAITING_TRIAGE"));
    }

    @Test
    @DisplayName("QA-API-02: titulo nulo retorna 400")
    void returns400ForNullTitle() throws Exception {
        submit("{\"title\":null,\"description\":\"Descricao valida\"}")
            .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("QA-API-03: titulo em branco retorna 400")
    void returns400ForBlankTitle() throws Exception {
        submit("{\"title\":\"   \",\"description\":\"Descricao valida\"}")
            .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("QA-API-04: descricao ausente retorna 400")
    void returns400ForMissingDescription() throws Exception {
        submit("{\"title\":\"Titulo valido\"}")
            .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("QA-API-05: JSON malformado retorna 400")
    void returns400ForMalformedJson() throws Exception {
        submit("{\"title\":")
            .andExpect(status().isBadRequest());
    }
}