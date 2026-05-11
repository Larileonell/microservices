package com.portal.api.client;

import com.portal.api.dto.CarPostDTO;
import com.portal.api.dto.OwnerPostDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;


import java.util.List;
import java.util.Objects;

@Component
public final class CarPostStoreClient {
    private final String USER_STORE_URI = "http://localhost:8080/api/v1/user";
    private final String POSTS_STORE_URI = "http://localhost:8080/api/v1/sales";

  @Autowired
  RestTemplate restTemplate;

    //Mostra o carros que tem a venda
    public List<CarPostDTO> carForSale() {
        ResponseEntity<CarPostDTO> responseEntity = restTemplate.getForEntity(POSTS_STORE_URI + "/cars", CarPostDTO.class);
        return List.of(Objects.requireNonNull(responseEntity.getBody()));
    }

    //cria um cliente atraves da url e salva o cliente no banco de dados do microserviço de vendas
    public void ownerPostsClient(OwnerPostDto ownerPostDto) {
        restTemplate.postForEntity(USER_STORE_URI, ownerPostDto, OwnerPostDto.class);
    }

    //atualiza atraves da url e salva cliente no banco de dados do microserviço de vendas

    public void changeCarForSaleClient(CarPostDTO carPostDTO, String id) {
        restTemplate.put(POSTS_STORE_URI + "/cars/" + id, carPostDTO, CarPostDTO.class);
    }

    //Deleta atraves da url e salva cliente no banco de dados do microserviço de vendas
    public void deleteCarForSaleClient(String id) {
        restTemplate.delete(POSTS_STORE_URI + "/cars/" + id);
    }


}