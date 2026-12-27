package pl.wsb.itlend.inventory.web;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureTestDatabase
@Transactional
class ApiErrorsTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("404: nie ma sprzętu")
    void missingEquipment() throws Exception {
        expect(mvc.perform(get("/api/equipment/999")), 404, "Nie ma sprzętu o id 999");
    }

    @Test
    @DisplayName("404: nie ma oddziału")
    void missingLocation() throws Exception {
        expect(add("TEST-0001", 999), 404, "Nie ma oddziału o id 999");
    }

    @Test
    @DisplayName("409: powtórzony numer seryjny")
    void duplicateSerialNumber() throws Exception {
        expect(add("DL-2024-0017", 1), 409, "Sprzęt o numerze seryjnym DL-2024-0017 już istnieje");
    }

    @Test
    @DisplayName("409: usuwanie wypożyczonego sprzętu")
    void deleteLoaned() throws Exception {
        expect(mvc.perform(delete("/api/equipment/1")), 409,
                "Sprzęt o id 1 jest wypożyczony, nie można go usunąć");
    }

    @Test
    @DisplayName("409: usuwanie sprzętu z historią wypożyczeń")
    void deleteWithHistory() throws Exception {
        expect(mvc.perform(delete("/api/equipment/2")), 409, "Operacja narusza powiązane dane");
    }

    @Test
    @DisplayName("400: id nie jest liczbą")
    void badId() throws Exception {
        expect(mvc.perform(get("/api/equipment/abc")), 400, "Zły parametr: id");
    }

    private ResultActions add(String serialNumber, long locationId) throws Exception {
        String body = """
                {"name":"Test","serialNumber":"%s","category":"LAPTOP",
                 "purchaseDate":"2025-01-15","purchasePrice":1000,"locationId":%d}
                """.formatted(serialNumber, locationId);
        return mvc.perform(post("/api/equipment").contentType(MediaType.APPLICATION_JSON).content(body));
    }

    private void expect(ResultActions result, int code, String detail) throws Exception {
        result.andExpect(status().is(code))
                .andExpect(jsonPath("$.status").value(code))
                .andExpect(jsonPath("$.detail").value(detail));
    }
}
