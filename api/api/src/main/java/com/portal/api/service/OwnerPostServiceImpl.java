package com.portal.api.service;

import com.portal.api.client.CarPostStoreClient;
import com.portal.api.dto.OwnerPostDto;
import org.springframework.beans.factory.annotation.Autowired;

public class OwnerPostServiceImpl  implements OwnerPostsClient {
    //Injeçao da dependecia
    @Autowired
    private CarPostStoreClient carPostStoreClient;

    //  Metodo para criar um cliente atraves da url e salva o cliente no banco de dados do microserviço de vendas
    @Override
    public void createOwnerCar(OwnerPostDto ownerPostDto) {
        carPostStoreClient.ownerPostsClient(ownerPostDto);
    }


}
