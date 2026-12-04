package pl.wsb.itlend.lending.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.itlend.lending.entity.Loan;

/**
 * Repozytorium wypożyczeń (tabela loan). Bez własnych metod:
 * dziedziczy findAll, findById, save, delete z JpaRepository.
 */
public interface LoanRepository extends JpaRepository<Loan, Long> {
}