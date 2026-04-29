package fr.izaalala.pixlife.repositories;

import fr.izaalala.pixlife.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<User, Integer> {

    Boolean existsByUsername(String username);
}
