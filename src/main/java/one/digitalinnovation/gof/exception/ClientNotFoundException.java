package one.digitalinnovation.gof.exception;

public class ClientNotFoundException extends RuntimeException{
    public ClientNotFoundException(Long id){
        super("Cliente não encontrado com id: "+id);
    }
}
