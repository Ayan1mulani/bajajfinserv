package Bajaj_test.bajajfinserv.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import Bajaj_test.bajajfinserv.modal.FinalQueryDto;
import Bajaj_test.bajajfinserv.modal.RequestDto;
import Bajaj_test.bajajfinserv.modal.ResponseDto;

@Service
public class WebhookService {

    @Autowired
    private RestTemplate restTemplate;

    public void executeFlow() {

        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        // Step 1: Create request body
        RequestDto request = new RequestDto();
        request.setName("John Doe");
        request.setRegNo("REG12347");
        request.setEmail("john@example.com");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<RequestDto> entity = new HttpEntity<>(request, headers);

        // Step 2: Call API
        ResponseEntity<ResponseDto> response = restTemplate.postForEntity(
                url, entity, ResponseDto.class);

        ResponseDto responseBody = response.getBody();

        System.out.println("Webhook URL: " + responseBody.getWebhook());
        System.out.println("Access Token: " + responseBody.getAccessToken());

        // Step 3: Solve SQL (IMPORTANT)
        String finalQuery = solveSql();

        // Step 4: Send result
        sendFinalQuery(responseBody.getWebhook(), responseBody.getAccessToken(), finalQuery);
    }

    private String solveSql() {
   return "SELECT p.amount AS SALARY, CONCAT(e.first_name, ' ', e.last_name) AS NAME, TIMESTAMPDIFF(YEAR, e.dob, CURDATE()) AS AGE, d.department_name FROM payments p JOIN employee e ON p.emp_id = e.emp_id JOIN department d ON e.department = d.department_id WHERE DAY(p.payment_time) <> 1 ORDER BY p.amount DESC LIMIT 1";
}

    private void sendFinalQuery(String webhookUrl, String token, String query) {

        FinalQueryDto body = new FinalQueryDto(query);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", token);

        HttpEntity<FinalQueryDto> entity = new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(
                webhookUrl, entity, String.class);

        System.out.println("Final Response: " + response.getBody());
    }
}