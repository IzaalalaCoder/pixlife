package fr.izaalala.pixlife.services;

import fr.izaalala.pixlife.dtos.CreateOrUpdateTrackerEntriesDTO;
import fr.izaalala.pixlife.dtos.TrackerEntriesDTO;
import fr.izaalala.pixlife.entity.Tracker;
import fr.izaalala.pixlife.entity.TrackerEntries;
import fr.izaalala.pixlife.entity.TrackerOptions;
import fr.izaalala.pixlife.entity.User;
import fr.izaalala.pixlife.exceptions.NotFoundException;
import fr.izaalala.pixlife.repositories.TrackersEntriesRepository;
import fr.izaalala.pixlife.repositories.TrackersOptionsRepository;
import fr.izaalala.pixlife.repositories.TrackersRepository;
import fr.izaalala.pixlife.repositories.UsersRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrackerEntriesService {

    // ATTRIBUTES

    private final TrackersEntriesRepository trackersEntriesRepository;
    private final TrackersRepository trackersRepository;
    private final TrackersOptionsRepository trackersOptionsRepository;
    private final UsersRepository usersRepository;

    // CONSTRUCTORS

    public TrackerEntriesService(TrackersEntriesRepository trackersEntriesRepository,
                                 TrackersRepository trackersRepository,
                                 TrackersOptionsRepository trackersOptionsRepository,
                                 UsersRepository usersRepository) {
        this.trackersEntriesRepository = trackersEntriesRepository;
        this.trackersRepository = trackersRepository;
        this.trackersOptionsRepository = trackersOptionsRepository;
        this.usersRepository = usersRepository;
    }

    // METHODS

    public void save(CreateOrUpdateTrackerEntriesDTO createOrUpdateTrackerEntriesDTO) {
        this.trackersEntriesRepository.save(this.getCreateTrackerEntriesDTOtoObject(createOrUpdateTrackerEntriesDTO));
    }

    public void update(CreateOrUpdateTrackerEntriesDTO createOrUpdateTrackerEntriesDTO, int id) {
        TrackerEntries trackerEntries =  trackersEntriesRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("TrackerEntries not found"));
        TrackerOptions trackerOptions = trackersOptionsRepository.findById(
                createOrUpdateTrackerEntriesDTO.optionId())
                .orElseThrow(() -> new NotFoundException("TrackerOption not found"));

        trackerEntries.setOption(trackerOptions);
        this.trackersEntriesRepository.save(trackerEntries);
    }

    public void delete(int id) {
        this.trackersEntriesRepository.deleteById(id);
    }

    public TrackerEntriesDTO getTrackerEntriesById(int id) {
        return getTrackerEntriesObjectToDTO(id);
    }

    public List<TrackerEntriesDTO> getTrackerEntriesByTrackerId(int id) {
        return this.trackersEntriesRepository.findByTrackerId(id).stream().map(
                (trackerEntries) -> getTrackerEntriesObjectToDTO(trackerEntries.getId())).toList();
    }

    // UTILS

    private TrackerEntries getCreateTrackerEntriesDTOtoObject(CreateOrUpdateTrackerEntriesDTO createOrUpdateTrackerEntriesDTO) {
        TrackerEntries trackerEntries;
        Tracker tracker = this.trackersRepository.findById(createOrUpdateTrackerEntriesDTO.trackerId())
                .orElseThrow(() -> new NotFoundException("Tracker not found"));

        TrackerOptions trackerOptions = this.trackersOptionsRepository.findById(createOrUpdateTrackerEntriesDTO.optionId())
                .orElseThrow(() -> new NotFoundException("TrackerOption not found"));

        User user = this.usersRepository.findById(createOrUpdateTrackerEntriesDTO.userId())
                .orElseThrow(() -> new NotFoundException("User not found"));

        trackerEntries = new TrackerEntries();
        trackerEntries.setTrackers(tracker);
        trackerEntries.setUser(user);
        trackerEntries.setEntryDate(createOrUpdateTrackerEntriesDTO.entryDate());
        trackerEntries.setOption(trackerOptions);

        return trackerEntries;
    }

    private TrackerEntriesDTO getTrackerEntriesObjectToDTO(int id) {
        TrackerEntries trackerEntries = this.trackersEntriesRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("TrackerEntries not found"));

        return new TrackerEntriesDTO(
                id,
                trackerEntries.getEntryDate(),
                trackerEntries.getTrackers().getId(),
                trackerEntries.getUser().getId(),
                trackerEntries.getTrackerOptions().getId()
        );

    }
}
