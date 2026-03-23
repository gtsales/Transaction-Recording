package luiz.sales.dev.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@AllArgsConstructor
@Builder
@Getter
public class TransactionDto {

	private Long id;
	private BigDecimal amount;
	private LocalDateTime timestamp;
	private long destination_account_id;
	private long source_account_id;
}
