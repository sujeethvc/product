package com.example.product.service;

import com.example.product.model.Data;
import com.example.product.repository.DataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class UserService {
    @Autowired

    private DataRepository datarepo;

    public List<Data> getdata() {
        return datarepo.findAll();

    }

    public  Data adddata(Data data) {
        return datarepo.save(data);
    }

    public String deleteData(Long id) {
        if (!datarepo.existsById(id)) {
            return "Product not found";
        }
        datarepo.deleteById(id);
        return "Delete success";
    }

    public List<Data> getDataByCatagory(String catagory) {
        List<Data> data = datarepo.findByCatagoryIgnoreCase(catagory);
        if (data.isEmpty()) {
            throw new RuntimeException("No products found for category: " + catagory);
        }
        return data;
    }

}
