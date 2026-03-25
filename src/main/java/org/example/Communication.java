package org.example;

import org.example.configuration.entity.User;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;


@Component
public class Communication {

    private final RestTemplate restTemplate;
    private String sessionId;

    public Communication(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    private static final String URL = "http://94.198.50.185:7081/api/users";


    public List<User> getAllUsers() {
        ResponseEntity<List<User>> responseEntity =
                restTemplate.exchange(URL, HttpMethod.GET, null
                        , new ParameterizedTypeReference<List<User>>() {
                        });
        sessionId = responseEntity.getHeaders().getFirst(HttpHeaders.SET_COOKIE);
        return responseEntity.getBody();

    }

    private HttpHeaders getHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.COOKIE, sessionId);
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }


    public String createUser(User user) {
        HttpEntity<User> entity = new HttpEntity<>(user, getHeaders());
        ResponseEntity<String> responseEntity = restTemplate.exchange
                (URL, HttpMethod.POST, entity, String.class);

        return responseEntity.getBody();
    }


    public String updateUser(User user) {
        HttpEntity<User> entity = new HttpEntity<>(user, getHeaders());

        ResponseEntity<String> responseEntity = restTemplate.exchange(
                URL, HttpMethod.PUT, entity, String.class
        );
        return responseEntity.getBody();
    }

    public String deteleUser(Long id) {
        HttpEntity<Void> entity = new HttpEntity<>(getHeaders());
        ResponseEntity<String> responseEntity = restTemplate.exchange(
                URL + "/" + id,
                HttpMethod.DELETE, entity, String.class);

        return responseEntity.getBody();
    }
}



