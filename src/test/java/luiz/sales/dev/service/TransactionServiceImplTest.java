package luiz.sales.dev.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import luiz.sales.dev.dtos.AccountRequestDto;
import luiz.sales.dev.dtos.TransactionRequestDto;
import luiz.sales.dev.exceptions.BusinessException;
import luiz.sales.dev.model.Account;
import luiz.sales.dev.model.Transaction;
import luiz.sales.dev.repository.AccountRepository;
import luiz.sales.dev.repository.TransactionRepository;

@ExtendWith(MockitoExtension.class)
public class TransactionServiceImplTest {
	
	@Mock
	private TransactionRepository transactionRepository;
	
	@Mock
	private AccountRepository accountRepository;
	
	@InjectMocks
	private TransactionServiceImpl transactionServiceImpl;
	
	@Captor
	private ArgumentCaptor<Transaction> transactionCaptor;
	
	@Test
	@DisplayName("Must successfully subtract the balance from the source account and add it to the destination account.")
	void mustRegisterNewTransaction() {
		
		Long sourceId = 1L;
	    Long destId = 2L;
		
		AccountRequestDto sourceAccountDto = new AccountRequestDto(sourceId);
		AccountRequestDto destinationAccountDto = new AccountRequestDto(destId);
		
		Account sourceAccountEntity = new Account(sourceId, "Luiz", BigDecimal.valueOf(1500));
		Account destinationAccountEntity = new Account(destId, "Lucas", BigDecimal.valueOf(500));
		
		TransactionRequestDto transactionRequestDto = new TransactionRequestDto(sourceAccountDto, destinationAccountDto, BigDecimal.valueOf(500));
		
		when(accountRepository.findById(sourceAccountDto.getId())).thenReturn(Optional.of(sourceAccountEntity));
		when(accountRepository.findById(destinationAccountDto.getId())).thenReturn(Optional.of(destinationAccountEntity));
		
		transactionServiceImpl.processTransaction(transactionRequestDto);
		
		verify(accountRepository, times(1)).findById(sourceId);
	    verify(accountRepository, times(1)).findById(destId);
		
		verify(transactionRepository, times(1)).save(transactionCaptor.capture());
		
		Transaction transaction = transactionCaptor.getValue();
		
		assertThat(transaction.getSourceAccount().getId()).isEqualTo(sourceAccountDto.getId());
		assertThat(transaction.getDestinationAccount().getId()).isEqualTo(destinationAccountDto.getId());
		assertThat(transaction.getAmount()).isEqualTo(transactionRequestDto.getAmount());
		
		assertThat(sourceAccountEntity.getBalance()).isEqualByComparingTo(BigDecimal.valueOf(1000));
	    assertThat(destinationAccountEntity.getBalance()).isEqualByComparingTo(BigDecimal.valueOf(1000));
	}
	
	@Test
	@DisplayName("Not allowed to do self transfer")
	void mustThrowBusinessExceptionForTryingToDoSelfTransfer() {
		
		Long sourceId = 1L;
	    Long destId = 1L;
		
		AccountRequestDto sourceAccountDto = new AccountRequestDto(sourceId);
		AccountRequestDto destinationAccountDto = new AccountRequestDto(destId);
		
		TransactionRequestDto transactionRequestDto = new TransactionRequestDto(sourceAccountDto, destinationAccountDto, BigDecimal.valueOf(500));
		
		BusinessException exception = assertThrows(BusinessException.class, () -> {
			transactionServiceImpl.processTransaction(transactionRequestDto);
		});
		
		assertThat(exception.getMessage()).isEqualTo("Not allowed to do self-transfer!");
	    assertThat(exception.getStatus()).isEqualTo(HttpStatus.CONFLICT);
	}
	
	@Test
	@DisplayName("Not enough money to complete the transaction")
	void mustThrowBusinessExceptionForNotEnoughMoneyToTransfer() {
		
		Long sourceId = 1L;
	    Long destId = 2L;
		
		AccountRequestDto sourceAccountDto = new AccountRequestDto(sourceId);
		AccountRequestDto destinationAccountDto = new AccountRequestDto(destId);
		
		Account sourceAccountEntity = new Account(sourceId, "Luiz", BigDecimal.valueOf(500));
		Account destinationAccountEntity = new Account(destId, "Lucas", BigDecimal.valueOf(500));
		
		when(accountRepository.findById(sourceAccountDto.getId())).thenReturn(Optional.of(sourceAccountEntity));
		when(accountRepository.findById(destinationAccountDto.getId())).thenReturn(Optional.of(destinationAccountEntity));
		
		TransactionRequestDto transactionRequestDto = new TransactionRequestDto(sourceAccountDto, destinationAccountDto, BigDecimal.valueOf(600));
		
		BusinessException exception = assertThrows(BusinessException.class, () -> {
			transactionServiceImpl.processTransaction(transactionRequestDto);
		});
		
		assertThat(exception.getMessage()).isEqualTo("Not enough money to complete the transaction!");
	    assertThat(exception.getStatus()).isEqualTo(HttpStatus.CONFLICT);
	}
}