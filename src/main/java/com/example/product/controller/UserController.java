package com.example.product.controller;

import com.example.product.model.Data;
import com.example.product.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin (origins = "http://localhost:5173")
@RequestMapping("/product")
public class UserController {
    @Autowired
    private UserService us;

    @GetMapping("/get")
    public List<Data> getData(){
        return us.getdata();
    }
    @PostMapping("/add")
    public Data adddata(@RequestBody Data data){
        return us.adddata(data);
    }
    @DeleteMapping("/delete/{id}")
    public String deletedata(@PathVariable Long id){
        return us.deleteData(id);
    }
    @GetMapping("/category/{catagory}")
    public List<Data> getByCatagory(@PathVariable("catagory") String catagory) {
        return us.getDataByCatagory(catagory);
    }


}
