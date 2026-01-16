package at.gv.bmbwf;

import at.gv.bmbwf.donationms.DonationMsApplication;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = DonationMsApplication.class)
@AutoConfigureMockMvc
public class DonationControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Nested
    class GetTests {

        @Test
        void all() throws Exception {
            mockMvc.perform(get("http://localhost:8082/api/donations"))
                    .andExpect(status().isOk())
                    .andExpect(content().json("""
                [
                   {
                     "id": 1,
                     "personId": 1,
                     "depositDate": "2024-09-04",
                     "amount": 25.00
                   },
                   {
                     "id": 2,
                     "personId": 2,
                     "depositDate": "2024-09-04",
                     "amount": 25.00
                   },
                   {
                     "id": 3,
                     "personId": 3,
                     "depositDate": "2024-09-04",
                     "amount": 25.00
                   },
                   {
                     "id": 4,
                     "personId": 4,
                     "depositDate": "2024-09-04",
                     "amount": 5.00
                   },
                   {
                     "id": 5,
                     "personId": 5,
                     "depositDate": "2024-09-04",
                     "amount": 35.00
                   },
                   {
                     "id": 6,
                     "personId": 6,
                     "depositDate": "2024-09-04",
                     "amount": 5.00
                   },
                   {
                     "id": 7,
                     "personId": 7,
                     "depositDate": "2024-09-05",
                     "amount": 22.00
                   },
                   {
                     "id": 8,
                     "personId": 8,
                     "depositDate": "2024-09-04",
                     "amount": 25.00
                   },
                   {
                     "id": 9,
                     "personId": 9,
                     "depositDate": "2024-09-06",
                     "amount": 25.00
                   },
                   {
                     "id": 10,
                     "personId": 10,
                     "depositDate": "2024-09-11",
                     "amount": 20.00
                   },
                   {
                     "id": 11,
                     "personId": 11,
                     "depositDate": "2024-09-04",
                     "amount": 25.00
                   },
                   {
                     "id": 12,
                     "personId": 12,
                     "depositDate": "2024-09-04",
                     "amount": 100.00
                   },
                   {
                     "id": 13,
                     "personId": 1,
                     "depositDate": "2024-10-06",
                     "amount": 15.00
                   },
                   {
                     "id": 14,
                     "personId": 5,
                     "depositDate": "2024-10-07",
                     "amount": 15.00
                   },
                   {
                     "id": 15,
                     "personId": 6,
                     "depositDate": "2024-10-07",
                     "amount": 15.00
                   },
                   {
                     "id": 16,
                     "personId": 7,
                     "depositDate": "2024-10-07",
                     "amount": 15.00
                   }
                 ]
            """));
        }

        @Test
        void getForPersonWorks() throws Exception {
            mockMvc.perform(get("http://localhost:8082/api/donation/person/1"))
                    .andExpect(status().isOk())
                    .andExpect(content().json("""
                [
                  {
                    "id": 1,
                    "personId": 1,
                    "depositDate": "2024-09-04",
                    "amount": 25.00
                  },
                  {
                    "id": 13,
                    "personId": 1,
                    "depositDate": "2024-10-06",
                    "amount": 15.00
                  }
                ]
            """));
        }

        @Test
        void getForPersonFailsForPersonNotFound() throws Exception {
            mockMvc.perform(get("http://localhost:8082/api/donation/person/404"))
                    .andExpect(status().isNotFound());;
        }
    }

    @Nested
    class saveTests {
        // NEEDS TO HAVE OTHER MICROSERVICES RUNNING
        @DirtiesContext
        @Test
        void saveDonationWorks() throws Exception {
            var json = """
                {
                    "id": null,
                    "personId": 1,
                    "depositDate": "2024-10-08",
                    "amount": 300.00
                }
            """;

            var request = post("http://localhost:8082/api/donations")
                    .contentType(APPLICATION_JSON)
                    .content(json);

            mockMvc.perform(request)
                    .andExpect(status().isCreated());
        }

        @DirtiesContext
        @Test
        void saveDonationFailsForPersonNotExisting() throws Exception {
            var json = """
            {
                "id": 17,
                "personId": 404,
                "depositDate": "2024-10-08",
                "amount": 300.00
            }
        """;

            var request = post("http://localhost:8082/api/donations")
                    .contentType(APPLICATION_JSON)
                    .content(json);

            mockMvc.perform(request)
                    .andExpect(status().isNotFound());
        }
    }
}
