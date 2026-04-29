package fr.izaalala.pixlife.repositories;

import fr.izaalala.pixlife.entity.Tracker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TrackersRepository extends JpaRepository<Tracker, Integer> {

    List<Tracker> findAllByUserId(int userId);
}
