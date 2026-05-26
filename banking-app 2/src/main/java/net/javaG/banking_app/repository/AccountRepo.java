package net.javaG.banking_app.repository;

// database helper, repo = database remote control

import net.javaG.banking_app.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
// JPA Repository is a Generic, so we need to pass in the entity name and the type of primitve key, which is long
public interface AccountRepo extends JpaRepository<Account, Long> {


}
