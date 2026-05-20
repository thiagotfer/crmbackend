package com.wtc.crmbackend.controller;

import com.wtc.crmbackend.model.Client;
import com.wtc.crmbackend.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ClientController {

    private final ClientRepository repository;

    @GetMapping
    public List<Client> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Client create(@RequestBody Client client) {
        if (client.getStatus() == null || client.getStatus().isBlank()) {
            client.setStatus("ACTIVE");
        }
        return repository.save(client);
    }
}