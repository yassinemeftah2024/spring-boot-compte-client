package tn.enis.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import tn.enis.dao.ClientRepository;
import tn.enis.dao.CompteRepository;
import tn.enis.entity.Client;

@AllArgsConstructor
@Transactional
@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final CompteRepository compteRepository;

    public void save(Client client) {
        clientRepository.save(client);
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public Client findById(Integer id) {
        return clientRepository.findById(id).orElse(null);
    }

    public void deleteById(Integer id) {
        // Delete all comptes belonging to this client first to avoid FK constraint
        compteRepository.deleteAll(compteRepository.findByClientId(id));
        clientRepository.deleteById(id);
    }

    public void update(Client client) {
        clientRepository.save(client);
    }

    public List<Client> search(String term) {
        return clientRepository.findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(term, term);
    }

    public long count() {
        return clientRepository.count();
    }
}