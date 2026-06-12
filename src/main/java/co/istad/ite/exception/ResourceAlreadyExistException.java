package co.istad.ite.exception;

import org.springframework.core.MethodParameter;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;

public class ResourceAlreadyExistException extends RuntimeException {

    public ResourceAlreadyExistException(){
        super();
    }

    public ResourceAlreadyExistException(String message){
        super(message);
    }

}
