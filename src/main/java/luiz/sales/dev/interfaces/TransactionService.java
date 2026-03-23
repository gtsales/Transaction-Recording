package luiz.sales.dev.interfaces;

import luiz.sales.dev.dtos.TransactionRequestDto;
import luiz.sales.dev.dtos.TransactionResponseDto;

public interface TransactionService {

	void processTransaction(TransactionRequestDto transactionRequestDto);
	TransactionResponseDto searchForAccountTransaction(Long id);
}
