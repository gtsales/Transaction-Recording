package luiz.sales.dev.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import luiz.sales.dev.dtos.TransactionDto;
import luiz.sales.dev.dtos.TransactionRequestDto;
import luiz.sales.dev.dtos.TransactionResponseDto;
import luiz.sales.dev.exceptions.BusinessException;
import luiz.sales.dev.exceptions.NotFoundException;
import luiz.sales.dev.interfaces.TransactionService;
import luiz.sales.dev.model.Account;
import luiz.sales.dev.model.Transaction;
import luiz.sales.dev.repository.AccountRepository;
import luiz.sales.dev.repository.TransactionRepository;

@Service
@Slf4j
public class TransactionServiceImpl implements TransactionService{

	private final TransactionRepository transactionRepository;
	
	private final AccountRepository accountRepository;
	
	public TransactionServiceImpl(TransactionRepository transactionRepository, AccountRepository accountRepository) {
		this.transactionRepository = transactionRepository;
		this.accountRepository = accountRepository;
	}
	
	@Override
	@Transactional
	public void processTransaction(TransactionRequestDto transactionRequestDto) {
		
		log.debug("Starting process transaction");
		
		if(transactionRequestDto.getSourceAccount().getId().equals(transactionRequestDto.getDestinationAccount().getId())) {
			
			log.error("Not allowed to do self-transfer!");
			
			throw new BusinessException("Not allowed to do self-transfer!", HttpStatus.CONFLICT);
		}
		
		Account sourceAccount = findAccount(transactionRequestDto.getSourceAccount().getId());
		Account destinationAccount = findAccount(transactionRequestDto.getDestinationAccount().getId());
		
		if(!isValidAmountForTransaction(sourceAccount, transactionRequestDto.getAmount())) {
			
			log.error("Not enough money to complete the transaction!");
			
			throw new BusinessException("Not enough money to complete the transaction!", HttpStatus.CONFLICT);
		}
		
		processTransfer(sourceAccount, destinationAccount, transactionRequestDto);
		
		Transaction transaction = createTransaction(sourceAccount, destinationAccount, transactionRequestDto);
		
		saveTransaction(transaction);
		
		log.debug("Finishing process transaction");
	}
	
	private boolean isValidAmountForTransaction(Account sourceAccount, BigDecimal amount) {
		
		log.debug("Starting validate amount for transaction");
		
		BigDecimal sourceBalance = sourceAccount.getBalance();
		return sourceBalance.compareTo(amount) >= 0;
	}
	
	private void processTransfer(Account sourceAccount, Account destinationAccount, TransactionRequestDto transactionRequestDto) {
		
		log.debug("Starting process transfer");
		
		sourceAccount.setBalance(sourceAccount.getBalance().subtract(transactionRequestDto.getAmount()));
		destinationAccount.setBalance(destinationAccount.getBalance().add(transactionRequestDto.getAmount()));
	}
	
	private Transaction createTransaction(Account sourceAccount, Account destinationAccount, TransactionRequestDto transactionRequestDto) {
		
		return Transaction.builder()
	            .sourceAccount(sourceAccount)
	            .destinationAccount(destinationAccount) 
	            .amount(transactionRequestDto.getAmount())
	            .build();
	}
	
	private Account findAccount(Long id) {
		
		log.debug("Starting find account");
		
		return accountRepository.findById(id).orElseThrow(() 
				-> new NotFoundException("No account found for ID: " + id , HttpStatus.NOT_FOUND));
	}
	
	private void saveTransaction(Transaction transaction) {
		
		log.debug("Starting save transaction");
		
		transactionRepository.save(transaction);
	}

	@Override
	public TransactionResponseDto searchForAccountTransaction(Long id) {
		
		List<Transaction> transactions = new ArrayList<>();
		
		transactions = transactionRepository.findAllBySourceAccountId(id);
		
		if(transactions.isEmpty()) {
			
			throw new NotFoundException("No transactions found for ID: " + id , HttpStatus.NOT_FOUND);
		}
		
		return convertTransactionToDto(transactions);
	}
	
	private TransactionResponseDto convertTransactionToDto(List<Transaction> transactions){
		
		TransactionResponseDto transactionsResponseDto = new TransactionResponseDto();
		
		transactions.stream().forEach(transaction -> {
			
			transactionsResponseDto.getTransactionsDtos().add(TransactionDto.builder()
					.id(transaction.getId())
					.amount(transaction.getAmount())
					.timestamp(transaction.getTimestamp())
					.destination_account_id(transaction.getDestinationAccount().getId())
					.source_account_id(transaction.getSourceAccount().getId())
					.build());
		});
		
		return transactionsResponseDto;
	}
}