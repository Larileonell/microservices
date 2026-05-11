package com.portal.api.service;

import com.portal.api.dto.CarPostDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CarPostStoreServiceImpl implements CarPostStoreService {


    @Autowired
    private CarPostStoreService carPostStoreService;

    @Override
    public List<CarPostDTO> getCarForSales() {
        return carPostStoreService.getCarForSales();
    }

    @Override
    public void changeCarForSales(CarPostDTO carPostDTO, String id) {
        carPostStoreService.changeCarForSales(carPostDTO, id);
    }

    @Override
    public void removeCarForSales(String id) {
        carPostStoreService.removeCarForSales(id);

    }
}
