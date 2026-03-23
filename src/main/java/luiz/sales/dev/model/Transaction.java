package luiz.sales.dev.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Transactions")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Transaction implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@Getter
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Getter
	@ManyToOne(fetch = FetchType.LAZY) 
    @JoinColumn(name = "source_account_id")
	private Account sourceAccount;
	
	@Getter
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_account_id")
	private Account destinationAccount;
	
	@Getter
	private BigDecimal amount;
	
	@Getter
	@CreationTimestamp
	private LocalDateTime timestamp;
}
