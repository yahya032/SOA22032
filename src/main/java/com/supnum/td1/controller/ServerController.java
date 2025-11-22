package com.supnum.td1.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.supnum.td1.entity.Server;
import com.supnum.td1.service.ServerService;

@RestController
@RequestMapping("/api/servers")  // Base URL pour ton API
public class ServerController {

    private final ServerService service;

    public ServerController(ServerService service) {
        this.service = service;
    }

    // GET : Lister tous les serveurs
    @GetMapping
    public List<Server> getAll() {
        return service.getAll();
    }

    // POST : Créer un nouveau serveur
    @PostMapping
    public Server add(@RequestBody Server s) {
        return service.add(s);
    }

    // PUT : Renommer un serveur
    @PutMapping("/{id}/rename")
    public Server rename(@PathVariable Long id, @RequestBody Server s) {
        return service.rename(id, s.getNom());
    }

    // PUT : Démarrer un serveur (etat = true)
    @PutMapping("/{id}/start")
    public Server start(@PathVariable Long id) {
        return service.start(id);
    }

    // PUT : Arrêter un serveur (etat = false)
    @PutMapping("/{id}/stop")
    public Server stop(@PathVariable Long id) {
        return service.stop(id);
    }

    // DELETE : Supprimer un serveur (ne peut pas être en cours d'exécution)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
