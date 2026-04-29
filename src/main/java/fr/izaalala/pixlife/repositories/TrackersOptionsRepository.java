package fr.izaalala.pixlife.repositories;

import fr.izaalala.pixlife.entity.TrackerOptions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TrackersOptionsRepository extends JpaRepository<TrackerOptions, Integer> {

    List<TrackerOptions> findAllByTrackerId(Integer id);
}
