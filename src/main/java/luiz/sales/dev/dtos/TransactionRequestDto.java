package luiz.sales.dev.dtos;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransactionRequestDto implements Serializable{

	private static final long serialVersionUID = 1L;

	@Getter
	@NotNull(message = "Não pode ser nulo")
	private AccountRequestDto sourceAccount;
	
	@Getter
	@NotNull(message = "Não pode ser nulo")
	private AccountRequestDto destinationAccount;
	
	@Getter
	@NotNull(message = "Não pode ser nulo")
	private BigDecimal amount;
}
