// Import statements for testing
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

import com.example.demo.model.MyClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.boot.test.web.client.TestRestTemplate;

/**
 * Integration test for MyController.
 * 
 * This test starts the full Spring Boot context and uses a random port.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ControllerIntegrationTest {

    // Injects the random port the server is running on
    @LocalServerPort
    private int port;

    // Provides a way to make HTTP requests to the running server
    @Autowired
    private TestRestTemplate restTemplate;

    /**
     * Test adding a new client via POST /clients/add
     */
    @Test
    public void testAddClientMisterBean() {
        // Create client object
        MyClient myClient = new MyClient("Mister", "Bean");

        // Set headers for JSON body
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Combine headers and body into an HttpEntity
        HttpEntity<MyClient> request = new HttpEntity<>(myClient, headers);

        // Build full URL including random port
        String url = "http://localhost:" + port + "/clients/add";

        // Make POST request
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, request, String.class);

        // Assert response body is "success"
        assertThat(response.getBody(), is(equalTo("success")));
    }
}
