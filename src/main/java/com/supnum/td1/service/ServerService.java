package com.supnum.td1.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.supnum.td1.entity.Server;
import com.supnum.td1.repository.ServerRepository;

@Service
public class ServerService {

    private final ServerRepository repo;

    public ServerService(ServerRepository repo) {
        this.repo = repo;
    }

    public List<Server> getAll() {
        return repo.findAll();
    }

    public Server add(Server s) {
        return repo.save(s);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
