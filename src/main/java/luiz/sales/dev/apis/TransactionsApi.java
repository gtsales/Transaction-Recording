package luiz.sales.dev.apis;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import luiz.sales.dev.dtos.TransactionRequestDto;
import luiz.sales.dev.dtos.TransactionResponseDto;

public interface TransactionsApi {

	ResponseEntity<Void> registerTransaction(@Valid @RequestBody TransactionRequestDto transactionRequestDto);
	ResponseEntity<TransactionResponseDto> accountsTransaction(@Valid @PathVariable Long id);
}
