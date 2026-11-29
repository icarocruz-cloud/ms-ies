package br.com.ted.ies;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** Testes dos endpoints do ms-ies (o Eureka fica desligado nos testes). */
@SpringBootTest(properties = "eureka.client.enabled=false")
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class IesControllerTest {

    @Autowired
    private MockMvc mvc;

    private static final String NOVA = """
            {"sigla":"UFBA","nome":"Universidade Federal da Bahia","email":"contato@ufba.br",
             "telefone":"(71) 3283-0000","reitor":"Reitor UFBA",
             "proReitorias":[{"nome":"Graduação","titular":"Fulano","nomeacao":"2024"}]}
            """;

    @Test
    void cargaInicialTemUcsal() throws Exception {
        mvc.perform(get("/api/admin/ies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].sigla").value("UCSAL"))
                .andExpect(jsonPath("$[0].status").value("ATIVO"));
    }

    @Test
    void cadastraComProReitoriaENasceAtiva() throws Exception {
        mvc.perform(post("/api/admin/ies").contentType(MediaType.APPLICATION_JSON).content(NOVA))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ATIVO"))
                .andExpect(jsonPath("$.dataCadastro").exists())
                .andExpect(jsonPath("$.proReitorias[0].titular").value("Fulano"));
    }

    @Test
    void validaCamposObrigatorios() throws Exception {
        mvc.perform(post("/api/admin/ies").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"sigla\":\"X\",\"nome\":\"X\",\"email\":\"errado\",\"telefone\":\"1\",\"reitor\":\"R\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem").value("E-mail inválido"));
    }

    @Test
    void siglaRepetidaDa400() throws Exception {
        mvc.perform(post("/api/admin/ies").contentType(MediaType.APPLICATION_JSON)
                        .content(NOVA.replace("UFBA", "UCSAL")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem").value("Já existe um registro com esses dados."));
    }

    @Test
    void inativaEReativa() throws Exception {
        mvc.perform(patch("/api/admin/ies/1/inativar")).andExpect(jsonPath("$.status").value("INATIVO"));
        mvc.perform(patch("/api/admin/ies/1/reativar")).andExpect(jsonPath("$.status").value("ATIVO"));
    }

    @Test
    void editaMantendoStatus() throws Exception {
        mvc.perform(patch("/api/admin/ies/1/inativar"));
        mvc.perform(put("/api/admin/ies/1").contentType(MediaType.APPLICATION_JSON)
                        .content(NOVA.replace("UFBA", "UCSAL")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("INATIVO"))
                .andExpect(jsonPath("$.proReitorias.length()").value(1));
    }

    @Test
    void internoDevolveResumoE404() throws Exception {
        mvc.perform(get("/interno/ies/1"))
                .andExpect(jsonPath("$.sigla").value("UCSAL"))
                .andExpect(jsonPath("$.status").value("ATIVO"));
        mvc.perform(get("/interno/ies/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.mensagem").value("IES não encontrada"));
    }

    @Test
    void excluiIes() throws Exception {
        mvc.perform(delete("/api/admin/ies/1")).andExpect(status().isOk());
        mvc.perform(get("/api/admin/ies")).andExpect(jsonPath("$.length()").value(0));
    }
}
