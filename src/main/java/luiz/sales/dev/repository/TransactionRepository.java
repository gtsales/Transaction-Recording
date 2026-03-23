package luiz.sales.dev.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import luiz.sales.dev.model.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>{

	@Query("SELECT t FROM Transaction t " +
		       "JOIN FETCH t.sourceAccount " +
		       "JOIN FETCH t.destinationAccount " +
		       "WHERE t.sourceAccount.id = :id OR t.destinationAccount.id = :id " +
		       "ORDER BY t.timestamp DESC")
	List<Transaction> findAllBySourceAccountId(Long id);
}
