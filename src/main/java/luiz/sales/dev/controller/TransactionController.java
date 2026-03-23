package luiz.sales.dev.controller;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import luiz.sales.dev.apis.TransactionsApi;
import luiz.sales.dev.dtos.TransactionRequestDto;
import luiz.sales.dev.dtos.TransactionResponseDto;
import luiz.sales.dev.interfaces.TransactionService;

@RestController
@RequestMapping("/transaction")
@Slf4j
public class TransactionController implements TransactionsApi{

	private final TransactionService transactionService;
	
	public TransactionController(TransactionService transactionService) {
		this.transactionService = transactionService;
	}
	
	@Override
	@PostMapping("/registerTransaction")
	public ResponseEntity<Void> registerTransaction(@Valid TransactionRequestDto transactionRequestDto) {
		
		log.debug("Starting register transaction");
		
		transactionService.processTransaction(transactionRequestDto);
		
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}

	@Override
	@GetMapping("/search/history/{id}")
	public ResponseEntity<TransactionResponseDto> accountsTransaction(@Valid Long id) {
		
		return ResponseEntity.status(HttpStatus.OK).body(transactionService.searchForAccountTransaction(id));
	}
}
