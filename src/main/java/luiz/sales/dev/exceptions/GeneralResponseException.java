package luiz.sales.dev.exceptions;

import java.io.Serializable;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class GeneralResponseException implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private String message;
	private HttpStatus status;
}
