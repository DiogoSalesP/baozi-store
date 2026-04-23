package com.example.baozistore.controller;

import com.example.baozistore.model.Client;
import com.example.baozistore.repository.ClientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {
    private final ClientRepository repository;

    public ClientController(ClientRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Client save(@RequestBody Client client) {
        return repository.save(client);
    }

    @GetMapping
    public List<Client> findAll() {
        return repository.findAll();
    }

    @GetMapping("{id}")
    public  Client findById(@PathVariable Long id) {
        return this.repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Client noT found"));
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @PutMapping("{id}")
    public Client update(@PathVariable Long id, @RequestBody Client newClient) {
        Client client = findById(id);
        client.setName(newClient.getName());
        client.setClientSince(newClient.getClientSince());
        return repository.save(client);
    }

}
