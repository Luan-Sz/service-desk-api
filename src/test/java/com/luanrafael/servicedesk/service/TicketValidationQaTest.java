package com.luanrafael.servicedesk.service;

import com.luanrafael.servicedesk.exception.InvalidTicketException;
import com.luanrafael.servicedesk.model.CreateTicketRequest;
import com.luanrafael.servicedesk.model.Ticket;
import com.luanrafael.servicedesk.model.TicketStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Particionamento de equivalencia: valores validos, nulos, vazios e em branco.
 * Testa regras de negocio sem servidor HTTP e sem banco de dados.
 */
class TicketValidationQaTest {
    private final TicketService service = new TicketService();

    private CreateTicketRequest request(String title, String description) {
        CreateTicketRequest body = new CreateTicketRequest();
        body.setTitle(title);
        body.setDescription(description);
        return body;
    }

    @Test
    @DisplayName("QA-UNIT-01: cria ticket valido preservando os campos")
    void validRequestPreservesFields() {
        Ticket ticket = service.createTicket(request("Erro no sistema", "Falha ao salvar registro"));
        assertEquals("Erro no sistema", ticket.getTitle());
        assertEquals("Falha ao salvar registro", ticket.getDescription());
    }

    @Test
    @DisplayName("QA-UNIT-02: rejeita titulo nulo")
    void rejectsNullTitle() {
        assertThrows(InvalidTicketException.class,
            () -> service.createTicket(request(null, "Descricao valida")));
    }

    @Test
    @DisplayName("QA-UNIT-03: rejeita titulo vazio")
    void rejectsEmptyTitle() {
        assertThrows(InvalidTicketException.class,
            () -> service.createTicket(request("", "Descricao valida")));
    }

    @Test
    @DisplayName("QA-UNIT-04: rejeita titulo com apenas espacos")
    void rejectsBlankTitle() {
        assertThrows(InvalidTicketException.class,
            () -> service.createTicket(request(" \t ", "Descricao valida")));
    }

    @Test
    @DisplayName("QA-UNIT-05: rejeita descricao nula")
    void rejectsNullDescription() {
        assertThrows(InvalidTicketException.class,
            () -> service.createTicket(request("Titulo valido", null)));
    }

    @Test
    @DisplayName("QA-UNIT-06: rejeita descricao vazia")
    void rejectsEmptyDescription() {
        assertThrows(InvalidTicketException.class,
            () -> service.createTicket(request("Titulo valido", "")));
    }

    @Test
    @DisplayName("QA-UNIT-07: rejeita descricao com apenas espacos")
    void rejectsBlankDescription() {
        assertThrows(InvalidTicketException.class,
            () -> service.createTicket(request("Titulo valido", " \n ")));
    }

    @Test
    @DisplayName("QA-UNIT-08: define estado inicial")
    void appliesDefaultTicketState() {
        Ticket ticket = service.createTicket(request("Falha login", "Usuario nao consegue entrar"));
        assertEquals(TicketStatus.WAITING_TRIAGE, ticket.getStatus());
        assertNull(ticket.getPriority());
        assertNotNull(ticket.getCreatedAt());
    }
}