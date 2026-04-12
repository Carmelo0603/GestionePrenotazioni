package it.epicode.gestioneprenotazioni.runners;

import it.epicode.gestioneprenotazioni.entities.*;
import it.epicode.gestioneprenotazioni.repositories.EdificioRepository;
import it.epicode.gestioneprenotazioni.repositories.PostazioneRepository;
import it.epicode.gestioneprenotazioni.repositories.UtenteRepository;
import it.epicode.gestioneprenotazioni.services.PrenotazioneService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@Slf4j
public class MainRunner implements CommandLineRunner {

    @Autowired
    private EdificioRepository edificioRepository;
    @Autowired
    private PostazioneRepository postazioneRepository;
    @Autowired
    private UtenteRepository utenteRepository;
    @Autowired
    private PrenotazioneService prenotazioneService;

    @Override
    public void run(String... args) throws Exception {
        log.info("Avvio caricamento dati dal Runner...");

        Edificio ed1 = new Edificio("Torre Tech", "Via Roma 1", "Milano");
        edificioRepository.save(ed1);

        Postazione p1 = new Postazione("P-001", "Postazione luminosa", TipoPostazione.OPENSPACE, 1, ed1);
        Postazione p2 = new Postazione("S-001", "Sala riunioni mega", TipoPostazione.SALA_RIUNIONI, 10, ed1);
        postazioneRepository.save(p1);
        postazioneRepository.save(p2);

        Utente u1 = new Utente("carme99", "Carmelo", "carmelo@example.com");
        Utente u2 = new Utente("dev_ninja", "Tizio Caio", "tizio@example.com");
        utenteRepository.save(u1);
        utenteRepository.save(u2);

        LocalDate domani = LocalDate.now().plusDays(1);

        try {
            prenotazioneService.salvaPrenotazione(u1, p1, domani);
            log.info("Prima prenotazione andata a buon fine.");

            log.info("Tento prenotazione doppia (dovrebbe fallire e bloccare il furbetto)...");
            prenotazioneService.salvaPrenotazione(u1, p2, domani);
        } catch (Exception e) {
            log.error("Errore (PREVISTO) durante la prenotazione: {}", e.getMessage());
        }

        List<Postazione> trovate = postazioneRepository.findByTipoAndEdificio_Citta(TipoPostazione.OPENSPACE, "Milano");
        log.info("Ricerca Derived Query: Trovate {} postazioni OPENSPACE a Milano", trovate.size());
    }
}
