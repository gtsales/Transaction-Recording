package luiz.sales.dev.exceptions;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class NotFoundException extends RuntimeException{

	private static final long serialVersionUID = 1L;

	private String message;
	private HttpStatus status;
}
