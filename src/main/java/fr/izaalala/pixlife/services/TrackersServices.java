package fr.izaalala.pixlife.services;

import fr.izaalala.pixlife.dtos.*;
import fr.izaalala.pixlife.entity.Tracker;
import fr.izaalala.pixlife.entity.TrackerOptions;
import fr.izaalala.pixlife.entity.User;
import fr.izaalala.pixlife.enums.Visibility;
import fr.izaalala.pixlife.exceptions.NotFoundException;
import fr.izaalala.pixlife.repositories.TrackersOptionsRepository;
import fr.izaalala.pixlife.repositories.TrackersRepository;
import fr.izaalala.pixlife.repositories.UsersRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TrackersServices {

    // ATTRIBUTES

    private final TrackersRepository trackersRepository;
    private final UsersRepository usersRepository;
    private final TrackersOptionsRepository trackersOptionsRepository;

    // CONSTRUCTORS

    public TrackersServices(TrackersRepository trackersRepository, UsersRepository usersRepository, TrackersOptionsRepository trackersOptionsRepository) {
        this.trackersRepository = trackersRepository;
        this.usersRepository = usersRepository;
        this.trackersOptionsRepository = trackersOptionsRepository;
    }

    // METHODS

    public List<TrackerDTO> getAll() {
        List<Tracker> trackers = trackersRepository.findAll();
        List<TrackerDTO> trackerDTOs = new ArrayList<>();
        for (Tracker tracker : trackers) {
            addTrackerDTO(trackerDTOs, tracker);
        }
        return trackerDTOs;
    }

    public List<TrackerDTO> getAllByUser(int userId) {
        return this.trackersRepository.findAllByUserId(userId).stream().map((tracker -> {
            List<TrackerOptionDTO> options =
                tracker.getTrackerOptions().stream().map((option ->
                    new TrackerOptionDTO(
                        option.getId(),
                        option.getName(),
                        option.getColor(),
                        tracker.getId()))).toList();
            return new TrackerDTO(
                tracker.getId(),
                tracker.getName(),
                tracker.getStartDate(),
                tracker.getEndDate(),
                tracker.getIsActive(),
                tracker.getVisibility(),
                userId,
                options);
        })).toList();
    }

    public TrackerDTO getById(int id) {
        Tracker tracker = trackersRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tracker not found"));
        List<TrackerOptionDTO> optionDTOS = tracker.getTrackerOptions().stream().map((option)
                -> new TrackerOptionDTO(option.getId(), option.getName(), option.getColor(),
                option.getTracker().getId())).toList();
        return new TrackerDTO(id, tracker.getName(), tracker.getStartDate(),
                tracker.getEndDate(), tracker.getIsActive(), tracker.getVisibility(),
                tracker.getUser().getId(), optionDTOS);
    }

    public void create(TrackerCreateDTO trackerCreateDTO) {
        Tracker tracker = trackerCreateDTOtoToTracker(trackerCreateDTO);

        for (TrackerOptions trackerOptions : tracker.getTrackerOptions()) {
            trackerOptions.setTracker(tracker);
        }

        this.trackersRepository.save(tracker);
    }

    @Transactional
    public void update(TrackerUpdateDTO trackerUpdateDTO) {
        Tracker tracker = this.trackersRepository.findById(trackerUpdateDTO.id())
                .orElseThrow(() -> new NotFoundException("Tracker not found"));

        tracker.setName(trackerUpdateDTO.name());
        tracker.setStartDate(trackerUpdateDTO.start_date());
        tracker.setEndDate(trackerUpdateDTO.end_date());
        tracker.setIsActive(trackerUpdateDTO.is_active());
        tracker.setVisibility(Visibility.valueOf(trackerUpdateDTO.visibility().toUpperCase()));

        Set<Integer> incomingIds = trackerUpdateDTO.options().stream()
                .map(TrackerOptionUpdateDTO::id)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        this.trackersOptionsRepository.findAllByTrackerId(tracker.getId()).stream()
                .filter(o -> !incomingIds.contains(o.getId()))
                .forEach(o -> this.trackersOptionsRepository.deleteById(o.getId()));

        tracker.getTrackerOptions().clear();

        for (TrackerOptionUpdateDTO optionDTO : trackerUpdateDTO.options()) {
            if (optionDTO.id() != null) {
                TrackerOptions exist = this.trackersOptionsRepository.findById(optionDTO.id()).orElse(null);
                if (exist != null) {
                    exist.setName(optionDTO.name());
                    exist.setColor(optionDTO.color());
                    tracker.addTrackerOptions(exist);
                }
            } else {
                TrackerOptions newOption = new TrackerOptions();
                newOption.setName(optionDTO.name());
                newOption.setColor(optionDTO.color());
                newOption.setTracker(tracker);
                tracker.addTrackerOptions(newOption);
            }
        }

        this.trackersRepository.save(tracker);
    }

    public void delete(int id) {
        this.trackersRepository.deleteById(id);
    }

    // UTILS

    private Tracker trackerCreateDTOtoToTracker(TrackerCreateDTO trackerCreateDTO) {
        if (trackerCreateDTO.userId() == null) {
            throw new NotFoundException("User not found");
        }

        Tracker tracker = new Tracker();

        User user = usersRepository.findById(trackerCreateDTO.userId())
                .orElseThrow(() -> new NotFoundException("User not found"));

        tracker.setName(trackerCreateDTO.name());
        tracker.setEndDate(trackerCreateDTO.end_date());
        tracker.setStartDate(trackerCreateDTO.start_date());
        tracker.setIsActive(trackerCreateDTO.is_active());
        tracker.setVisibility(Visibility.valueOf(trackerCreateDTO.visibility().toUpperCase()));
        tracker.setUser(user);

        List<TrackerOptions> options = trackerCreateDTO.options()
                .stream()
                .map(optionDTO -> {
                    TrackerOptions option = new TrackerOptions();
                    option.setName(optionDTO.name());
                    option.setColor(optionDTO.color());
                    return option;
                })
                .toList();

        tracker.setTrackerOptions(options);
        return tracker;
    }

    private void addTrackerDTO(List<TrackerDTO> trackerDTOs, Tracker tracker) {
        List<TrackerOptionDTO> optionDTOS = tracker.getTrackerOptions().stream().map((option)
                -> new TrackerOptionDTO(option.getId(), option.getName(), option.getColor(),
                option.getTracker().getId())).toList();
        trackerDTOs.add(new TrackerDTO(tracker.getId(), tracker.getName(), tracker.getStartDate(),
                tracker.getEndDate(), tracker.getIsActive(), tracker.getVisibility(),
                tracker.getUser().getId(), optionDTOS));
    }
}
