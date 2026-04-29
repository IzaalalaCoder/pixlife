package fr.izaalala.pixlife.repositories;

import fr.izaalala.pixlife.entity.TrackerEntries;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TrackersEntriesRepository extends JpaRepository<TrackerEntries, Integer> {

    List<TrackerEntries> findByTrackerId(Integer id);

    void deleteByOptionId(Integer id);
}
