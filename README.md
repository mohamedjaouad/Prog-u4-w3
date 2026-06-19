ho usato la strategia di ereditarietà JOINED per Libro e Rivista
(sottoclassi di ElementoCatalogo), per mantenere lo schema normalizzato:
campi comuni nella tabella padre catalogo, campi specifici nelle tabelle figlie.

Tra Prestito e Utente/ElementoCatalogo ho usato relazioni
Many To One unidirezionali sul lato Prestito un utente può avere più
prestiti attivi, e uno stesso elemento può essere prestato più volte nel tempo
