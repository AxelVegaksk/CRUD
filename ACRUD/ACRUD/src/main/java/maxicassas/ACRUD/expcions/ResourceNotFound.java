package maxicassas.ACRUD.expcions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFound extends RuntimeException {

    public ResourceNotFound() {
        super("No se encontro el usuario con esta ID");
    }

    public ResourceNotFound(String message) {
        super(message);
    }
}
