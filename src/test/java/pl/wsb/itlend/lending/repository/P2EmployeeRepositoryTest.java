package pl.wsb.itlend.lending.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import pl.wsb.itlend.lending.entity.Employee;
import pl.wsb.itlend.lending.entity.LoanStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employees;

    @Test
    @DisplayName("P2 Którzy pracownicy mają co najmniej jedno wypożyczenie o podanym statusie (np. OVERDUE)? Każdy pracownik tylko raz.")
    void p2EmployeesWithLoanStatus() {
        List<Employee> found = employees.withLoanStatus(LoanStatus.OVERDUE);

        // w data.sql przeterminowane (OVERDUE) jest tylko wypożyczenie nr 3: Tomasz Zieliński
        assertThat(found)
                .extracting(Employee::getLastName)
                .containsExactly("Zieliński");
    }
}