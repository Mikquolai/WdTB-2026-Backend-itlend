package pl.wsb.itlend.lending.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.itlend.lending.entity.Employee;
import pl.wsb.itlend.lending.entity.LoanStatus;

import java.util.List;

/**
 * Repozytorium pracowników (tabela employee).
 */
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // P2: pracownicy z co najmniej jednym wypożyczeniem o podanym statusie; każdy tylko raz
    @Query("""
            select distinct e
            from Loan l join l.employee e
            where l.status = :status
            """)
    List<Employee> withLoanStatus(@Param("status") LoanStatus status);
}