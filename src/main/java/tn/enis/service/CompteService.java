package tn.enis.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import tn.enis.dao.CompteRepository;
import tn.enis.entity.Compte;

@AllArgsConstructor
@Transactional
@Service
public class CompteService {

    private final CompteRepository compteRepository;

    public void save(Compte compte) {
        compteRepository.save(compte);
    }

    public List<Compte> findAll() {
        return compteRepository.findAll();
    }

    public Compte findById(Integer rib) {
        return compteRepository.findById(rib).orElse(null);
    }

    public void deleteById(Integer rib) {
        compteRepository.deleteById(rib);
    }

    public void update(Compte compte) {
        compteRepository.save(compte);
    }

    public List<Compte> findByClientId(Integer id) {
        return compteRepository.findByClientId(id);
    }

    public long count() {
        return compteRepository.count();
    }

    public Float sumSolde() {
        Float sum = compteRepository.sumSolde();
        return sum != null ? sum : 0f;
    }
}