package it.epicode.gestioneprenotazioni.services;

import it.epicode.gestioneprenotazioni.entities.Postazione;
import it.epicode.gestioneprenotazioni.entities.Prenotazione;
import it.epicode.gestioneprenotazioni.entities.Utente;
import it.epicode.gestioneprenotazioni.repositories.PrenotazioneRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@Slf4j
public class PrenotazioneService {

    private final PrenotazioneRepository prenotazioneRepository;

    @Autowired
    public PrenotazioneService(PrenotazioneRepository prenotazioneRepository) {
        this.prenotazioneRepository = prenotazioneRepository;
    }

    public void salvaPrenotazione(Utente utente, Postazione postazione, LocalDate data) {
        if (prenotazioneRepository.existsByPostazioneAndDataPrenotazione(postazione, data)) {
            throw new RuntimeException("La postazione " + postazione.getCodiceUnivoco() + " è già prenotata per il " + data);
        }

        if (prenotazioneRepository.existsByUtenteAndDataPrenotazione(utente, data)) {
            throw new RuntimeException("L'utente " + utente.getUsername() + " ha già una prenotazione per il " + data);
        }

        Prenotazione p = new Prenotazione(utente, postazione, data);
        prenotazioneRepository.save(p);
        log.info("Prenotazione salvata con successo per {} in data {}", utente.getUsername(), data);
    }
}
