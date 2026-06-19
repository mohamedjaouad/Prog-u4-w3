package MohamedJaouad.Exception;

public class NotFoundException extends RuntimeException{
    public NotFoundException(String id) {
        super("nessun elemento trovato con id/codice: " + id);
    }
}
