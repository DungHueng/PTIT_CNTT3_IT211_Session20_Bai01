package re.session20_bai01.repository;
import re.session20_bai01.entity.Employee;
import re.session20_bai01.entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {
    Optional<Token> findByTokenValue(String tokenValue);

    List<Token> findAllByEmployeeAndRevokedFalseAndExpiredFalse(Employee employee);
}
