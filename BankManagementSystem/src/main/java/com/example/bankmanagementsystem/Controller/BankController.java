package com.example.bankmanagementsystem.Controller;

import com.example.bankmanagementsystem.ApiResponse.ApiResponse;
import com.example.bankmanagementsystem.Model.Customers;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/bank")
public class BankController {

    ArrayList<Customers> bank = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Customers> getCustomers(){
        return bank;
    }

    @PostMapping("/add")
    public ApiResponse addCustomer(@RequestBody Customers customer){

        if(customer.getBalance() < 0){
            return new ApiResponse("Balance cannot be negative");
        }

        for(Customers c : bank){
            if(c.getId().equals(customer.getId())){
                return new ApiResponse("ID already exists");
            }
        }

        bank.add(customer);
        return new ApiResponse("Customer added successfully");
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateCustomer(@PathVariable String id, @RequestBody Customers newCustomer) {

        for (Customers c : bank) {
            if (c.getId().equals(id)) {

                if (newCustomer.getBalance() < 0) {
                    return new ApiResponse("Balance cannot be negative");
                }

                c.setUserName(newCustomer.getUserName());
                c.setBalance(newCustomer.getBalance());

                return new ApiResponse("Customer updated successfully");
            }
        }
        return new ApiResponse("Customer not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteCustomer(@PathVariable String id){
        for(int i = 0; i < bank.size(); i++){
            if(bank.get(i).getId().equals(id)){
                bank.remove(i);
                return new ApiResponse("Customer deleted successfully");
            }
        }
        return new ApiResponse("Customer not found");
    }

    @PutMapping("/deposit/{id}/{amount}")
    public ApiResponse deposit(@PathVariable String id, @PathVariable double amount){

        if(amount <= 0){
            return new ApiResponse("Amount must be greater than 0");
        }

        for(Customers c : bank){
            if(c.getId().equals(id)){
                c.setBalance(c.getBalance() + amount);
                return new ApiResponse("Deposit successful");
            }
        }
        return new ApiResponse("Customer not found");
    }

    @PutMapping("/withdraw/{id}/{amount}")
    public ApiResponse withdraw(@PathVariable String id, @PathVariable double amount){

        if(amount <= 0){
            return new ApiResponse("Amount must be greater than 0");
        }

        for(Customers c : bank){
            if(c.getId().equals(id)){

                if(c.getBalance() < amount){
                    return new ApiResponse("Insufficient balance");
                }

                c.setBalance(c.getBalance() - amount);
                return new ApiResponse("Withdraw successful");
            }
        }
        return new ApiResponse("Customer not found");
    }


}
