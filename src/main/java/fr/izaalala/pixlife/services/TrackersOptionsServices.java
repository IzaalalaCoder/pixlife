package fr.izaalala.pixlife.services;

import fr.izaalala.pixlife.dtos.TrackerOptionCreateDTO;
import fr.izaalala.pixlife.dtos.TrackerOptionDTO;
import fr.izaalala.pixlife.dtos.TrackerOptionUpdateDTO;
import fr.izaalala.pixlife.entity.Tracker;
import fr.izaalala.pixlife.entity.TrackerOptions;
import fr.izaalala.pixlife.exceptions.NotFoundException;
import fr.izaalala.pixlife.repositories.TrackersEntriesRepository;
import fr.izaalala.pixlife.repositories.TrackersOptionsRepository;
import fr.izaalala.pixlife.repositories.TrackersRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class TrackersOptionsServices {

    // ATTRIBUTES

    private final TrackersOptionsRepository trackersOptionsRepository;
    private final TrackersRepository trackersRepository;
    private final TrackersEntriesRepository trackersEntriesRepository;

    // CONSTRUCTORS

    public TrackersOptionsServices(TrackersOptionsRepository trackersOptionsRepository,
                                   TrackersRepository trackersRepository,
                                   TrackersEntriesRepository trackersEntriesRepository) {
        this.trackersOptionsRepository = trackersOptionsRepository;
        this.trackersRepository = trackersRepository;
        this.trackersEntriesRepository = trackersEntriesRepository;
    }

    // METHODS

    public void create(TrackerOptionCreateDTO trackerOptionCreateDTO) {
        TrackerOptions trackerOptions = new TrackerOptions();
        Tracker tracker = this.trackersRepository.findById(trackerOptionCreateDTO.trackerId())
                .orElseThrow(() -> new NotFoundException("Tracker not found"));
        trackerOptions.setName(trackerOptionCreateDTO.name());
        trackerOptions.setColor(trackerOptionCreateDTO.color());
        trackerOptions.setTracker(tracker);
        this.trackersOptionsRepository.save(trackerOptions);
    }

    public List<TrackerOptionDTO> getTrackerOptionsByTrackerId(int trackerId) {
        Tracker tracker = this.trackersRepository.findById(trackerId)
                .orElseThrow(() -> new NotFoundException("Tracker not found"));
        List<TrackerOptionDTO> trackerOptionDTOs = new ArrayList<>();

        for (TrackerOptions trackerOptions : tracker.getTrackerOptions()) {
            trackerOptionDTOs.add(getTrackerOptions(trackerOptions.getId()));
        }

        return trackerOptionDTOs;
    }

    @Transactional
    public void delete(int id) {
        TrackerOptions trackerOptions = this.trackersOptionsRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("TrackerOptions not found"));

        trackerOptions.getTracker().removeTrackerOptions(trackerOptions);
        this.trackersRepository.save(trackerOptions.getTracker());
        this.trackersEntriesRepository.deleteByOptionId(id);
        this.trackersOptionsRepository.deleteById(id);
    }

    public void update(TrackerOptionUpdateDTO trackerOptionsUpdateDTO) {
        TrackerOptions trackerOptions = this.trackersOptionsRepository.findById(
                trackerOptionsUpdateDTO.id())
                .orElseThrow(() -> new NotFoundException("TrackerOptions not found"));

        trackerOptions.setName(trackerOptionsUpdateDTO.name());
        trackerOptions.setColor(trackerOptionsUpdateDTO.color());
        this.trackersOptionsRepository.save(trackerOptions);
    }

    public TrackerOptionDTO getTrackerOptions(int id) {
        TrackerOptions trackerOptions = this.trackersOptionsRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("TrackerOptions not found"));
        return new TrackerOptionDTO(id, trackerOptions.getName(), trackerOptions.getColor(),
                trackerOptions.getTracker().getId());
    }
}
