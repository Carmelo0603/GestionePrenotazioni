Questo è l'applicativo backend per la gestione delle postazioni aziendali, sviluppato con Spring Boot, Java, e PostgreSQL. Il progetto sfrutta Spring Data JPA per mappare il database e Lombok per ridurre il codice ripetitivo.

Struttura del progetto
Il database si chiama "gestioneprenotazioni" e si basa su quattro entità principali: gli edifici ospitano le postazioni (che possono essere openspace, private o sale riunioni). Gli utenti, registrati con email e username univoci, effettuano le prenotazioni per occupare una postazione in una determinata giornata.

Regole del sistema
Per evitare che il database si riempia di dati senza senso, il livello service include dei controlli specifici: un utente non può prenotare più postazioni per lo stesso giorno e nessuno può prenotare una postazione che risulta già occupata.

Come avviare l'applicazione

Crea un database vuoto su pgAdmin chiamato gestioneprenotazioni.

Inserisci la tua password di Postgres nel file application.properties.

Avvia il progetto da IntelliJ.

Al primo avvio, l'applicazione creerà automaticamente le tabelle. Il componente MainRunner inserirà alcuni dati fittizi di prova e testerà la logica di business simulando una prenotazione valida e una doppia per forzare l'errore del sistema.