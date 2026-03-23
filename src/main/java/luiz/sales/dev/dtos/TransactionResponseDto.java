package luiz.sales.dev.dtos;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class TransactionResponseDto {

	private List<TransactionDto> transactionsDtos  = new ArrayList<>();
}
